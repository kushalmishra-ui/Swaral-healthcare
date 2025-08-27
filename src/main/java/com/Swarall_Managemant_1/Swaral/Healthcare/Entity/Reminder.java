package com.Swarall_Managemant_1.Swaral.Healthcare.Entity;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.ReminderRepeatType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Reminder {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID reminderId;
    @Column(name = "patient_id")
    private UUID patientId;
    private UUID medicineId;

    private LocalTime time;
    private String repeat;
    private LocalDate startDate;
    private LocalDate endDate;

    @ManyToOne
    private Patient patient;

    private ReminderRepeatType reminderRepeatType;
}
