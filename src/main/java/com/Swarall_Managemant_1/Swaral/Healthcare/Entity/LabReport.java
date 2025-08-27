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
public class LabReport {

    @Id
    @GeneratedValue
    private UUID reportID;

    private String reportType;
    private LocalDate reportDate;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String fileURL;

    private boolean isFromLabTest;
    private boolean labTestBooked;

    @Column(name = "parent_id")
    private UUID parentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", insertable = false, updatable = false)
    @JsonIgnore
    private Patient patient;

    @Column(name = "childid")
    private UUID childId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "childid", insertable = false, updatable = false)
    @JsonIgnore
    private Child child;

}
