package com.Swarall_Managemant_1.Swaral.Healthcare.service;


import com.Swarall_Managemant_1.Swaral.Healthcare.dto.VaccinationDTO;

import java.util.List;
import java.util.UUID;

public interface VaccinationService {
    VaccinationDTO createVaccination(VaccinationDTO dto);
    VaccinationDTO getVaccinationById(UUID id);
    List<VaccinationDTO> getVaccinationsByPatientId(UUID patientId);
    VaccinationDTO updateVaccination(UUID id, VaccinationDTO dto);
    VaccinationDTO patchVaccination(UUID id, VaccinationDTO dto);
    void deleteVaccination(UUID id);
}
