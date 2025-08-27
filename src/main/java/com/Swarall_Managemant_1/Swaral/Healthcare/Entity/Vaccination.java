package com.Swarall_Managemant_1.Swaral.Healthcare.Entity;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.VaccineType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Vaccination {

    @Id
    @GeneratedValue
    private UUID vaccinationID;

    private String vaccineName;

    private int doseNumber; // Values: 1 to 5

    private LocalDate dateGiven;

    private LocalDate nextDueDate;

    @Enumerated(EnumType.ORDINAL)
    private VaccineType vaccineType;


    private String proofFileURL;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "child_id")
    private Child child;
}
