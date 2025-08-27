package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.MedicineDTO;

import java.util.List;
import java.util.UUID;

public interface MedicineService {

    MedicineDTO createMedicine(MedicineDTO dto);

    List<MedicineDTO> getMedicinesByPrescriptionId(UUID prescriptionId);

    MedicineDTO getMedicineById(UUID id);

    MedicineDTO updateMedicine(UUID id, MedicineDTO dto);

    MedicineDTO patchMedicine(UUID id, MedicineDTO dto);

    void deleteMedicine(UUID id);

}
