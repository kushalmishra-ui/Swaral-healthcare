package com.Swarall_Managemant_1.Swaral.Healthcare.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String email;
    private String token;
    private String role;
}
