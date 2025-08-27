package com.Swarall_Managemant_1.Swaral.Healthcare.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Medicine {

    @Id
    @GeneratedValue( strategy = GenerationType. UUID)
    private UUID medicineID;

    @Column(nullable = false)
    private UUID prescriptionID;

    private String name;

    private String dosage;

    private String frequency;

    private String duration;

    private LocalDate startDate;

    private LocalDate endDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", insertable = false, updatable = false)
    @JsonIgnore
    private Patient patient;
    private UUID patientId;  // ✅ CORRECT: camelCase
}

