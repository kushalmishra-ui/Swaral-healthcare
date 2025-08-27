package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.AuthRequest;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.AuthResponse;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PatientDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ChildDTO;

public interface AuthService {
    AuthResponse registerPatient(PatientDTO patientDTO);
    AuthResponse registerChild(ChildDTO childDTO);
    AuthResponse login(AuthRequest request);
}
