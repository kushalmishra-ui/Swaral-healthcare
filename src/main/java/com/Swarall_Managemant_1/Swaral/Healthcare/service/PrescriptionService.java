package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PrescriptionDTO;

import java.util.List;
import java.util.UUID;

public interface PrescriptionService {
    PrescriptionDTO createPrescription(PrescriptionDTO dto);
    List<PrescriptionDTO> getPrescriptionsByPatientId(UUID patientId);
    PrescriptionDTO getPrescriptionById(UUID id);
    PrescriptionDTO updatePrescription(UUID id, PrescriptionDTO dto);
    PrescriptionDTO patchPrescription(UUID id, PrescriptionDTO dto);
    void deletePrescription(UUID id);
}
