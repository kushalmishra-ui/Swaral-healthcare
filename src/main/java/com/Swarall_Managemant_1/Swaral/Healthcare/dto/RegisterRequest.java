package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private boolean isChild; // true if registering child
}

