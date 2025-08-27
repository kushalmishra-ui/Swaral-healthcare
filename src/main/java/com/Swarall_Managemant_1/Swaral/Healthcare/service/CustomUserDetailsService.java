package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ChildRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final PatientRepository patientRepo;
    private final ChildRepository childRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return patientRepo.findByEmail(email)
                .map(p -> User.withUsername(p.getEmail())
                        .password(p.getPassword())
                        .roles("PATIENT")
                        .build())
                .or(() -> childRepo.findByEmail(email)
                        .map(c -> User.withUsername(c.getEmail())
                                .password(c.getPassword())
                                .roles("CHILD")
                                .build()))
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }
}

