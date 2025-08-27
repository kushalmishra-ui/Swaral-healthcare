package com.Swarall_Managemant_1.Swaral.Healthcare.Entity;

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

public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID prescriptionID;

    private String doctorName;

    private LocalDate dateUploaded;

    private String notes;

    private String imageURL;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "childid") // no nullable = false
    @JsonIgnore
    private Child child;
}
