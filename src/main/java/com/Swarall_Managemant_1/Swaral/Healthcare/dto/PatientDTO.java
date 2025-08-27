package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Gender;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Role;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PatientDTO {

    private UUID patientId;
    private String name;
    private String email;
    private String password;
    private String phone;
    private Boolean isAdmin;
    private UUID accountId;
    private Gender gender;
    private boolean isPresent;
    private Role role;

}

