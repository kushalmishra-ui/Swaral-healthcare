package com.Swarall_Managemant_1.Swaral.Healthcare.Entity;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Gender;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

@Entity

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "patient")
public class Patient implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "patient_id")
    private UUID patientId;

    private String name;

    @Email
    @NotEmpty
    @Column(unique = true)
    private String email;

    @Pattern(
            regexp = "^\\+\\d{10,15}$",
            message = "Phone number must include country code (e.g. +919876543210)"
    )
    private String phone;
    private String password;
    @Enumerated(EnumType.STRING)
    private Gender gender;

    private Boolean isAdmin;


    private UUID accountId;
    private Role role;
    private boolean isPresent;


    @Override public Collection<? extends GrantedAuthority> getAuthorities() { return List.of(); }
    @Override public String getUsername() { return email; }
    @Override public String getPassword() { return password; }
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}

