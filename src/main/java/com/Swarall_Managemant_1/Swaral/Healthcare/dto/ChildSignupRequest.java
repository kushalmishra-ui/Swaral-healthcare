package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Gender;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class ChildSignupRequest {
    private UUID parentId;
    private String name;
    private String email;
    private String password;
    private String mobileNumber;
    private LocalDate dob;
    private Gender gender;
}
