package com.Swarall_Managemant_1.Swaral.Healthcare.service;


import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Child;
import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Prescription;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.PatientResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.PrescriptionResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PrescriptionDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ChildRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository repository;

    @Autowired
    private final PatientRepository patientRepository;


    @Autowired
    private final ChildRepository childRepository; // Make sure to inject this too

    @Override
    public PrescriptionDTO createPrescription(PrescriptionDTO dto) {
        // ✅ Validate that either patientID or childID is provided, but not both
        if (dto.getPatientID() != null && dto.getChildId() != null) {
            throw new IllegalArgumentException("Prescription can't be linked to both patient and child.");
        }

        if (dto.getPatientID() == null && dto.getChildId() == null) {
            throw new IllegalArgumentException("Prescription must be linked to either patient or child.");
        }

        // ✅ Initialize prescription builder
        Prescription.PrescriptionBuilder builder = Prescription.builder()
                .doctorName(dto.getDoctorName())
                .notes(dto.getNotes())
                .imageURL(dto.getImageURL())
                .dateUploaded(LocalDate.now());

        // ✅ Link to Patient or Child
        if (dto.getPatientID() != null) {
            Patient patient = patientRepository.findById(dto.getPatientID())
                    .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found with ID: " + dto.getPatientID()));
            builder.patient(patient);
        }

        if (dto.getChildId() != null) {
            Child child = childRepository.findById(dto.getChildId())
                    .orElseThrow(() -> new RuntimeException("Child not found with ID: " + dto.getChildId())); // or custom exception
            builder.child(child);
        }

        // ✅ Save and return
        Prescription saved = repository.save(builder.build());
        return mapToDTO(saved);
    }





    @Override
    public List<PrescriptionDTO> getPrescriptionsByPatientId(UUID patientId) {
        return repository.findByPatient_PatientId(patientId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PrescriptionDTO getPrescriptionById(UUID id) {
        Prescription prescription = repository.findById(id)
                .orElseThrow(() -> new PrescriptionResourceNotFoundException("Prescription not found with ID: " + id));
        return mapToDTO(prescription);
    }

    @Override
    public PrescriptionDTO updatePrescription(UUID id, PrescriptionDTO dto) {
        Prescription prescription = repository.findById(id)
                .orElseThrow(() -> new PrescriptionResourceNotFoundException("Prescription not found with ID: " + id));

        prescription.setDoctorName(dto.getDoctorName());
        prescription.setNotes(dto.getNotes());
        prescription.setImageURL(dto.getImageURL());
        prescription.setDateUploaded(dto.getDateUploaded() != null ? dto.getDateUploaded() : LocalDate.now());

        return mapToDTO(repository.save(prescription));


    }



    @Override
    public PrescriptionDTO patchPrescription(UUID id, PrescriptionDTO dto) {
        Prescription prescription = repository.findById(id)
                .orElseThrow(() -> new PrescriptionResourceNotFoundException("Prescription not found with ID: " + id));

        if (dto.getDoctorName() != null) prescription.setDoctorName(dto.getDoctorName());
        if (dto.getNotes() != null) prescription.setNotes(dto.getNotes());
        if (dto.getImageURL() != null) prescription.setImageURL(dto.getImageURL());

        return mapToDTO(repository.save(prescription));
    }

    @Override
    public void deletePrescription(UUID id) {
        if (!repository.existsById(id)) {
            throw new PrescriptionResourceNotFoundException("Prescription not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    private PrescriptionDTO mapToDTO(Prescription p) {
        return PrescriptionDTO.builder()
                .prescriptionID(p.getPrescriptionID())
                .patientID(p.getPatient() != null ? p.getPatient().getPatientId() : null)
                .ChildId(p.getChild() != null ? p.getChild().getChildId() : null)
                .doctorName(p.getDoctorName())
                .dateUploaded(p.getDateUploaded())
                .notes(p.getNotes())
                .imageURL(p.getImageURL())
                .build();
    }

}

