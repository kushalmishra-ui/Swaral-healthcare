package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Patient;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.VaccineType;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.VaccineType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class VaccinationDTO {

    private UUID vaccinationID;

    private UUID patientID;



    private int doseNumber;

    private LocalDate dateGiven;

    private LocalDate nextDueDate;

    private String proofFileURL;

    private String notes;

    @Enumerated(EnumType.STRING)
    private VaccineType vaccineName;


}

