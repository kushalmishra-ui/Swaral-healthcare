package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Child;
import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.ChildNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.PatientResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ChildDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ChildRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ChildServiceImpl implements ChildService {

    private final ChildRepository childRepo;
    private final PatientRepository patientRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public ChildDTO createChild(UUID parentId, ChildDTO dto) {

        Patient parent = patientRepo.findById(parentId)
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found: " + parentId));

        boolean minor = Period.between(dto.getDob(), LocalDate.now()).getYears() < 18;

        Child child = Child.builder()
                .parentId(parentId)
                .patient(parent)
                .password(dto.getPassword())
                .name(dto.getName())
                .dob(dto.getDob())
                .gender(dto.getGender())
                .mobileNumber(minor ? null : dto.getMobileNumber())
                .email(minor ? null : dto.getEmail())
                .minor(minor)
                .role(dto.getRole())
                .build();

        return toDTO(childRepo.save(child));
    }

    @Override
    public ChildDTO getChild(UUID id) {
        Child child = childRepo.findById(id)
                .orElseThrow(() -> new ChildNotFoundException("Child not found: " + id));
        return toDTO(child);
    }

    @Override
    public List<ChildDTO> getByParent(UUID parentId) {
        return childRepo.findByParentId(parentId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public void deleteChild(UUID id) {
        if (!childRepo.existsById(id))
            throw new ChildNotFoundException("Child not found: " + id);
        childRepo.deleteById(id);
    }

    /* mapper */
    private ChildDTO toDTO(Child c) {
        return ChildDTO.builder()
                .childId(c.getChildId())
                .parentId(c.getParentId())
                .password(c.getPassword())
                .name(c.getName())
                .dob(c.getDob())
                .gender(c.getGender())
                .mobileNumber(c.getMobileNumber())
                .email(c.getEmail())
                .Isminor(c.isMinor())
                .role(c.getRole())
                .build();
    }
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // Attempt to find a user in the Patient repository
        return patientRepo.findByEmail(email)
                .map(patient -> // If a patient is found, map it to a UserDetails object
                        org.springframework.security.core.userdetails.User
                                .withUsername(patient.getEmail())
                                .password(passwordEncoder.encode(patient.getPassword())) // IMPORTANT: Use encoded password
                                .roles("PATIENT")
                                .build())
                // If not found, attempt to find a user in the Child repository
                .or(() -> childRepo.findByEmail(email)
                        .map(child -> // If a child is found, map it to a UserDetails object
                                org.springframework.security.core.userdetails.User
                                        .withUsername(child.getEmail())
                                        .password(passwordEncoder.encode(child.getPassword())) // IMPORTANT: Use encoded password
                                        .roles("CHILD")
                                        .build()))
                // If neither user is found, throw a UsernameNotFoundException
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }


}
