package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PrescriptionDTO {

    private UUID prescriptionID;

    private UUID patientID;

    private String doctorName;

    private LocalDate dateUploaded;

    private String notes;

    private String imageURL;
    private  UUID ChildId;
}

