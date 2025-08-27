package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.PatientResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PatientDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ChildRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;
    private final ChildRepository childRepository;

    public PatientServiceImpl(PatientRepository repository, ChildRepository childRepository) {
        this.repository = repository;
        this.childRepository = childRepository;
    }

    private void checkAccess(UUID requesterId, UUID targetAccountId) {
        Patient requester = repository.findById(requesterId)
                .orElseThrow(() -> new PatientResourceNotFoundException("Requester not found"));
        if (!requester.getIsAdmin() && !requester.getPatientId().equals(requesterId))
            throw new SecurityException("Access Denied");
        if (!requester.getAccountId().equals(targetAccountId))
            throw new SecurityException("Cross-account access denied");
    }

    private PatientDTO mapToDTO(Patient patient) {
        return PatientDTO.builder()
                .patientId(patient.getPatientId())
                .name(patient.getName())
                .email(patient.getEmail())
                .password(patient.getPassword())
                .phone(patient.getPhone())
                .isAdmin(patient.getIsAdmin())
                .gender(patient.getGender())
                .accountId(patient.getAccountId())
                .isPresent(patient.isPresent())
                .role(patient.getRole())
                .build();
    }

    @Override
    public PatientDTO createPatient(PatientDTO dto) {
        Patient patient = Patient.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .password(dto.getPassword())
                .isAdmin(dto.getIsAdmin())
                .gender(dto.getGender())
                .accountId(dto.getAccountId())
                .isPresent(dto.isPresent())
                .role(dto.getRole()).build();

        return mapToDTO(repository.save(patient));
    }

    @Override
    public List<PatientDTO> getAllPatients(UUID requesterId) {
        Patient requester = repository.findById(requesterId)
                .orElseThrow(() -> new PatientResourceNotFoundException("Requester not found"));

        if (requester.getIsAdmin()) {
            return repository.findByAccountId(requester.getAccountId())
                    .stream()
                    .map(this::mapToDTO)
                    .collect(Collectors.toList());
        } else {
            return List.of(mapToDTO(requester));
        }
    }

    @Override
    public PatientDTO getPatientById(UUID id, UUID requesterId) {
        Patient target = repository.findById(id)
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found"));
        checkAccess(requesterId, target.getAccountId());
        return mapToDTO(target);
    }

    @Override
    public PatientDTO updatePatient(UUID id, PatientDTO dto, UUID requesterId) {
        Patient existing = repository.findById(id)
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found"));
        checkAccess(requesterId, existing.getAccountId());

        existing.setName(dto.getName());
        existing.setPhone(dto.getPhone());
        existing.setEmail(dto.getEmail());
        existing.setPassword(dto.getPassword());
        return mapToDTO(repository.save(existing));
    }

    @Override
    public PatientDTO patchPatient(UUID id, PatientDTO dto, boolean isAdmin, UUID requesterId) {
        Patient existing = repository.findById(id)
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found"));
        checkAccess(requesterId, existing.getAccountId());

        if (dto.getName() != null) existing.setName(dto.getName());
        if (dto.getPhone() != null) existing.setPhone(dto.getPhone());
        if (dto.getEmail() != null) existing.setEmail(dto.getEmail());

        return mapToDTO(repository.save(existing));
    }

    @Override
    public PatientDTO deletePatient(UUID id, UUID requesterId) {
        Patient existing = repository.findById(id)
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found"));
        checkAccess(requesterId, existing.getAccountId());
        repository.delete(existing);
        return null; // Could return a DTO or confirmation message if needed
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return  repository.findByEmail(email)
                .map(patient -> User.withUsername(patient.getEmail())
                        .password(patient.getPassword()) // no re-encoding
                        .roles("PATIENT")
                        .build())
                .or(() ->  childRepository.findByEmail(email)
                        .map(child -> User.withUsername(child.getEmail())
                                .password(child.getPassword())
                                .roles("CHILD")
                                .build()))
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }

}
