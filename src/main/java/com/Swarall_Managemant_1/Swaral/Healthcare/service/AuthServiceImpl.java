package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Child;
import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.*;

import com.Swarall_Managemant_1.Swaral.Healthcare.jwt.JwtUtil;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ChildRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final PatientRepository patientRepo;
    private final ChildRepository childRepo;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authManager;
    private final PasswordEncoder encoder;

    @Override
    public AuthResponse registerPatient(PatientDTO dto) {
        try {
            if (dto.getAccountId() == null || dto.getGender() == null || dto.getPhone() == null) {
                throw new IllegalArgumentException("Required fields are missing in Patient");
            }
            Patient patient = Patient.builder()
                    .name(dto.getName())
                    .email(dto.getEmail())
                    .password(encoder.encode(dto.getPassword()))
                    .phone(dto.getPhone())
                    .gender(dto.getGender())
                    .accountId(dto.getAccountId())
                    .isAdmin(dto.getIsAdmin())
                    .isPresent(dto.isPresent()) // ✅ Adjusted
                    .role(dto.getRole())
                    .build();

            patientRepo.save(patient);
            String token = jwtUtil.generateToken(patient.getEmail(), "PATIENT");

            return AuthResponse.builder()
                    .email(patient.getEmail())
                    .token(token)
                    .role("PATIENT")
                    .build();
        } catch (Exception e) {
            e.printStackTrace(); // 🔍 Log actual error
            throw new RuntimeException("Failed to register patient: " + e.getMessage());
        }
    }



    @Override
    public AuthResponse registerChild(ChildDTO dto) {
        Child child = Child.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(encoder.encode(dto.getPassword()))
                .dob(dto.getDob())
                .gender(dto.getGender())
                .parentId(dto.getParentId())
                .minor(dto.isIsminor())
                .role(dto.getRole())
                .build();

        childRepo.save(child);
        String token = jwtUtil.generateToken(child.getEmail(), "CHILD");

        return AuthResponse.builder()
                .email(child.getEmail())
                .token(token)
                .role("CHILD")
                .build();
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        try {
            // Authenticate credentials
            authManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
            );
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid email or password.");
        }

        // Fetch patient
        Patient patient = patientRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found after authentication."));

        if (patient.getRole() == null) {
            throw new IllegalStateException("Role is not set for user.");
        }

        // Generate JWT
        String token = jwtUtil.generateToken(patient.getEmail(), patient.getRole().name());

        return AuthResponse.builder()
                .email(patient.getEmail())
                .token(token)
                .role(patient.getRole().name())
                .build();
    }
}



