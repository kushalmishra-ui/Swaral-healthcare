package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.AuthRequest;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.AuthResponse;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PatientDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ChildDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/patient/signup")
    public ResponseEntity<AuthResponse> signupPatient(@RequestBody PatientDTO patientDTO) {
        return ResponseEntity.ok(authService.registerPatient(patientDTO));
    }


        @PostMapping("/child/signup")
        public ResponseEntity<AuthResponse> signupChild(@RequestBody ChildDTO childDTO) {
            return ResponseEntity.ok(authService.registerChild(childDTO));
        }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
    }

