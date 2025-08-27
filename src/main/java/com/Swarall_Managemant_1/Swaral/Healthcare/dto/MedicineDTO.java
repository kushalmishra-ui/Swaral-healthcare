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
public class MedicineDTO {

    private UUID medicineID;

    private UUID prescriptionID;

    private String name;

    private String dosage;

    private String frequency;

    private String duration;

    private LocalDate startDate;

    private LocalDate endDate;
}

