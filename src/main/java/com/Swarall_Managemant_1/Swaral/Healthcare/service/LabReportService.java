package com.Swarall_Managemant_1.Swaral.Healthcare.service;


import com.Swarall_Managemant_1.Swaral.Healthcare.dto.LabReportDTO;

import java.util.List;
import java.util.UUID;

public interface LabReportService {
    LabReportDTO createLabReport(LabReportDTO dto);
    LabReportDTO getLabReportById(UUID id);
    List<LabReportDTO> getLabReportsByPatientId(UUID patientId);

    List<LabReportDTO> getLabReportByChildId(UUID childId);

    List<LabReportDTO> getLabReportsByChildId(UUID childId);

    LabReportDTO updateLabReport(UUID id, LabReportDTO dto);
    LabReportDTO patchLabReport(UUID id, LabReportDTO dto);
    void deleteLabReport(UUID id);

    List<LabReportDTO>getLabReportsByChildtId(UUID childId);
}

