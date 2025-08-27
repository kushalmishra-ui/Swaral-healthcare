package com.Swarall_Managemant_1.Swaral.Healthcare.service;


import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PatientDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.UUID;

public interface PatientService extends UserDetailsService {
    PatientDTO createPatient(PatientDTO dto);
    List<PatientDTO> getAllPatients(UUID requesterId);
    PatientDTO getPatientById(UUID patientId, UUID requesterId);
    PatientDTO updatePatient(UUID id, PatientDTO dto, UUID requesterId);
    PatientDTO patchPatient(UUID id, PatientDTO dto, boolean isAdmin, UUID requesterId);
    PatientDTO deletePatient(UUID id, UUID requesterId);
}

