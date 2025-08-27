package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Gender;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Role;
import jakarta.persistence.Column;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ChildDTO {

    private UUID childId;
    private UUID parentId;
    private String password;
    private String name;
    private LocalDate dob;
    private Gender gender;

    private String mobileNumber;
    private String email;

    private boolean Isminor;
    private Role role;
}
