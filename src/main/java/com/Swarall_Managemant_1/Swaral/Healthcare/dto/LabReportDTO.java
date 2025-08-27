package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class LabReportDTO {
    private UUID reportID;
    private UUID patientID;
    private UUID childId;
    private String reportType;
    private LocalDate reportDate;
    private String description;
    private String fileURL;
    private boolean isFromLabTest;
    private boolean labTestBooked;
}