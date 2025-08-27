package com.Swarall_Managemant_1.Swaral.Healthcare.repository;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository


public interface PatientRepository extends JpaRepository<Patient, UUID> {
    List<Patient> findByAccountId(UUID accountId);
    Optional<Patient> findByEmail(String email); // ✅ Fix this
}
