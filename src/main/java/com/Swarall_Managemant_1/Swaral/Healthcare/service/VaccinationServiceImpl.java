package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Vaccination;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.PatientResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.VaccinationResourceNotFound;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.VaccinationDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.VaccinationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VaccinationServiceImpl implements VaccinationService {

    private final VaccinationRepository repository;

    @Autowired
    private final PatientRepository patientRepository;


    @Override
    public VaccinationDTO createVaccination(VaccinationDTO dto) {
        Patient patient = patientRepository.findById(dto.getPatientID())
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found with ID: " + dto.getPatientID()));

        Vaccination v = Vaccination.builder()
                .patient(patient)
                .vaccineType(dto.getVaccineName())
                .doseNumber(dto.getDoseNumber())
                .dateGiven(dto.getDateGiven())
                .nextDueDate(dto.getNextDueDate())
                .proofFileURL(dto.getProofFileURL())
                .notes(dto.getNotes())
                .build();

        return mapToDTO(repository.save(v));
    }


    @Override
    public VaccinationDTO getVaccinationById(UUID id) {
        Vaccination v = repository.findById(id)
                .orElseThrow(() -> new VaccinationResourceNotFound("Vaccination not found: " + id));
        return mapToDTO(v);
    }

    @Override
    public List<VaccinationDTO> getVaccinationsByPatientId(UUID patientId) {
        return repository.findByPatient_PatientId(patientId)
                .stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public VaccinationDTO updateVaccination(UUID id, VaccinationDTO dto) {
        Vaccination v = repository.findById(id)
                .orElseThrow(() -> new VaccinationResourceNotFound("Vaccination not found: " + id));

        v.setVaccineType(dto.getVaccineName());
        v.setDoseNumber(dto.getDoseNumber());
        v.setDateGiven(dto.getDateGiven());
        v.setNextDueDate(dto.getNextDueDate());
        v.setProofFileURL(dto.getProofFileURL());
        v.setNotes(dto.getNotes());

        return mapToDTO(repository.save(v));
    }

    @Override
    public VaccinationDTO patchVaccination(UUID id, VaccinationDTO dto) {
        Vaccination v = repository.findById(id)
                .orElseThrow(() -> new VaccinationResourceNotFound("Vaccination not found: " + id));

        if (dto.getVaccineName() != null) v.setVaccineType(dto.getVaccineName());
        if (dto.getDoseNumber() > 0) v.setDoseNumber(dto.getDoseNumber());
        if (dto.getDateGiven() != null) v.setDateGiven(dto.getDateGiven());
        if (dto.getNextDueDate() != null) v.setNextDueDate(dto.getNextDueDate());
        if (dto.getProofFileURL() != null) v.setProofFileURL(dto.getProofFileURL());
        if (dto.getNotes() != null) v.setNotes(dto.getNotes());

        return mapToDTO(repository.save(v));
    }

    @Override
    public void deleteVaccination(UUID id) {
        if (!repository.existsById(id)) {
            throw new VaccinationResourceNotFound("Vaccination not found: " + id);
        }
        repository.deleteById(id);
    }

    private VaccinationDTO mapToDTO(Vaccination v) {
        return VaccinationDTO.builder()
                .vaccinationID(v.getVaccinationID())
                .patientID(v.getPatient().getPatientId())
                .vaccineName(v.getVaccineType())
                .doseNumber(v.getDoseNumber())
                .dateGiven(v.getDateGiven())
                .nextDueDate(v.getNextDueDate())
                .proofFileURL(v.getProofFileURL())
                .notes(v.getNotes())
                .build();
    }
}
