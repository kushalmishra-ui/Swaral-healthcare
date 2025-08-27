package com.Swarall_Managemant_1.Swaral.Healthcare.Entity;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Gender;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Data                       // ⇒ includes @Getter, @Setter, @ToString, @EqualsAndHashCode
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "childrens")
public class Child implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID childId;                   // ✅ camelCase everywhere

    @Column(name = "parent_id")
    private UUID parentId;

    /* Relation (read‑only): */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id", insertable = false, updatable = false)
    @JsonIgnore
    private Patient patient;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private LocalDate dob;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Pattern(
            regexp = "^\\+\\d{10,15}$",
            message = "Phone number must include country code (e.g. +919876543210)"
    )
    private String mobileNumber;

    @Email
    @NonNull
    @Column(unique = true)
    private String email;
    private String password;
    private Role role;

    private boolean minor;                 // ✅ camelCase field

    /** computed getter (optional) */
    public boolean isMinor() {
        return minor;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return "";
    }

    @Override
    public String getUsername() {
        return "";
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }

}
