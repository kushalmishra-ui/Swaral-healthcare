package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Medicine;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.MedicineResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.MedicineDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MedicineServiceImpl implements MedicineService {

        private final MedicineRepository repository;



        @Override
        public MedicineDTO createMedicine(MedicineDTO dto) {
            Medicine medicine = Medicine.builder()
                    .prescriptionID(dto.getPrescriptionID())
                    .name(dto.getName())
                    .dosage(dto.getDosage())
                    .frequency(dto.getFrequency())
                    .duration(dto.getDuration())
                    .startDate(dto.getStartDate())
                    .endDate(dto.getEndDate())
                    .build();

            return mapToDTO(repository.save(medicine));
        }

        @Override
        public List<MedicineDTO> getMedicinesByPrescriptionId(UUID prescriptionId) {
            return repository.findByPrescriptionID(prescriptionId)
                    .stream()
                    .map(this::mapToDTO)
                    .collect(Collectors.toList());
        }

        @Override
        public MedicineDTO getMedicineById(UUID id) {
            Medicine medicine = repository.findById(id)
                    .orElseThrow(() -> new MedicineResourceNotFoundException("Medicine not found with ID: " + id));
            return mapToDTO(medicine);
        }

        @Override
        public MedicineDTO updateMedicine(UUID id, MedicineDTO dto) {
            Medicine medicine = repository.findById(id)
                    .orElseThrow(() -> new MedicineResourceNotFoundException("Medicine not found with ID: " + id));

            medicine.setName(dto.getName());
            medicine.setDosage(dto.getDosage());
            medicine.setFrequency(dto.getFrequency());
            medicine.setDuration(dto.getDuration());
            medicine.setStartDate(dto.getStartDate());
            medicine.setEndDate(dto.getEndDate());

            return mapToDTO(repository.save(medicine));
        }

        @Override
        public MedicineDTO patchMedicine(UUID id, MedicineDTO dto) {
            Medicine medicine = repository.findById(id)
                    .orElseThrow(() -> new MedicineResourceNotFoundException("Medicine not found with ID: " + id));

            if (dto.getName() != null) medicine.setName(dto.getName());
            if (dto.getDosage() != null) medicine.setDosage(dto.getDosage());
            if (dto.getFrequency() != null) medicine.setFrequency(dto.getFrequency());
            if (dto.getDuration() != null) medicine.setDuration(dto.getDuration());
            if (dto.getStartDate() != null) medicine.setStartDate(dto.getStartDate());
            if (dto.getEndDate() != null) medicine.setEndDate(dto.getEndDate());

            return mapToDTO(repository.save(medicine));
        }

        @Override
        public void deleteMedicine(UUID id) {
            if (!repository.existsById(id)) {
                throw new MedicineResourceNotFoundException("Medicine not found with ID: " + id);
            }
            repository.deleteById(id);
        }

        private MedicineDTO mapToDTO(Medicine m) {
            return MedicineDTO.builder()
                    .medicineID(m.getMedicineID())
                    .prescriptionID(m.getPrescriptionID())
                    .name(m.getName())
                    .dosage(m.getDosage())
                    .frequency(m.getFrequency())
                    .duration(m.getDuration())
                    .startDate(m.getStartDate())
                    .endDate(m.getEndDate())
                    .build();
        }
    }
