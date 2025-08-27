package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;
// other imports

@Data
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReminderDTO {
    private UUID reminderId;
    private UUID medicineId;
    private UUID patientId;
    private LocalTime time;
    private String repeat; // or ReminderRepeatType if changed
    private LocalDate startDate;
    private LocalDate endDate;
}

