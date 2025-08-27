
package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;


import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PatientDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/patients")

 @RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;



    // Assume requesterId is passed for simplicity (ideally from JWT)
    @PostMapping
    public ResponseEntity<PatientDTO> createPatient(@RequestBody PatientDTO patientDTO) {
        return new ResponseEntity<>(patientService.createPatient(patientDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public String getPatient(@PathVariable String id) {
        return "Patient ID: " + id;
    }

    @GetMapping("/{requesterId}")
    public ResponseEntity<List<PatientDTO>> getAllPatients(@PathVariable UUID requesterId) {
        return (ResponseEntity<List<PatientDTO>>) patientService.getAllPatients(requesterId);
    }

    @GetMapping("/{id}/{requesterId}")
    public PatientDTO getPatientById(@PathVariable UUID id, @PathVariable UUID requesterId) {
        return patientService.getPatientById(id, requesterId);
    }

    @PutMapping("/{id}/{requesterId}")
    public PatientDTO updatePatient(@PathVariable UUID id, @PathVariable UUID requesterId,
                                    @RequestBody PatientDTO dto) {
        System.out.println("✅ PUT mapping hit for patient ID: " + id);
        return patientService.updatePatient(id, dto, requesterId);
    }

    @PatchMapping("/{id}/{requesterId}")
    public PatientDTO patchPatient(@PathVariable UUID id,
                                   @RequestBody PatientDTO dto,
                                   @RequestParam boolean isAdmin,
                                   @RequestParam UUID accountId) {
        return patientService.patchPatient(id, dto, isAdmin,accountId);
    }

    @DeleteMapping("/{id}/{requesterId}")
    public PatientDTO deletePatient(@PathVariable UUID id, @PathVariable UUID requesterId) {
        return patientService.deletePatient(id, requesterId);

    }
}

