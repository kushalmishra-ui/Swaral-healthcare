package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.LabReport;
import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.LabReportResourceNotFound;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.PatientResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.LabReportDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ChildRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.LabReportRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static java.util.stream.StreamSupport.stream;

@Service
@RequiredArgsConstructor
public class LabReportServiceImpl implements LabReportService {

    private final LabReportRepository repository;

    @Autowired
    private final PatientRepository patientRepository;

    @Autowired
    private final ChildRepository childRepository;

    @Override
    public LabReportDTO createLabReport(LabReportDTO dto) {
        // Step 1: Fetch patient
        Patient patient = patientRepository.findById(dto.getPatientID())
                .orElseThrow(() -> new PatientResourceNotFoundException("Patient not found with ID: " + dto.getPatientID()));

        // Step 2: Create LabReport entity
        LabReport report = LabReport.builder()
                .patient(patient)
                .reportType(dto.getReportType())
                .reportDate(dto.getReportDate())
                .description(dto.getDescription())
                .fileURL(dto.getFileURL())
                .isFromLabTest(dto.isFromLabTest())
                .labTestBooked(dto.isLabTestBooked())
                .build();

        return mapToDTO(repository.save(report));
    }




    @Override
    public LabReportDTO getLabReportById(UUID id) {
        LabReport report = repository.findById(id)
                .orElseThrow(() -> new LabReportResourceNotFound("Lab Report not found with ID: " + id));
        return mapToDTO(report);
    }

    @Override
    public List<LabReportDTO> getLabReportsByPatientId(UUID patientId) {
        return repository.findByPatient_PatientId(patientId)
                .stream().map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<LabReportDTO> getLabReportByChildId(UUID childId) {
        return List.of();
    }

    @Override
    public List<LabReportDTO> getLabReportsByChildId(UUID childId) {
        return List.of();
    }


    @Override
    public LabReportDTO updateLabReport(UUID id, LabReportDTO dto) {
        LabReport report = repository.findById(id)
                .orElseThrow(() -> new LabReportResourceNotFound("Lab Report not found with ID: " + id));

        report.setReportType(dto.getReportType());
        report.setReportDate(dto.getReportDate());
        report.setDescription(dto.getDescription());
        report.setFileURL(dto.getFileURL());
        report.setFromLabTest(dto.isFromLabTest());
        report.setLabTestBooked(dto.isLabTestBooked());

        return mapToDTO(repository.save(report));
    }

    @Override
    public LabReportDTO patchLabReport(UUID id, LabReportDTO dto) {
        LabReport report = repository.findById(id)
                .orElseThrow(() -> new LabReportResourceNotFound("Lab Report not found with ID: " + id));

        if (dto.getReportType() != null) report.setReportType(dto.getReportType());
        if (dto.getReportDate() != null) report.setReportDate(dto.getReportDate());
        if (dto.getDescription() != null) report.setDescription(dto.getDescription());
        if (dto.getFileURL() != null) report.setFileURL(dto.getFileURL());
        report.setFromLabTest(dto.isFromLabTest());
        report.setLabTestBooked(dto.isLabTestBooked());

        return mapToDTO(repository.save(report));
    }

    @Override
    public void deleteLabReport(UUID id) {
        if (!repository.existsById(id)) {
            throw new LabReportResourceNotFound("Lab Report not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<LabReportDTO> getLabReportsByChildtId(UUID childId) {
        return List.of();
    }


    private LabReportDTO mapToDTO(LabReport r) {
        return LabReportDTO.builder()
                .reportID(r.getReportID())
                .patientID(r.getPatient().getPatientId())
                .reportType(r.getReportType())
                .reportDate(r.getReportDate())
                .description(r.getDescription())
                .fileURL(r.getFileURL())
                .isFromLabTest(r.isFromLabTest())
                .labTestBooked(r.isLabTestBooked())
                .build();
    }
}

