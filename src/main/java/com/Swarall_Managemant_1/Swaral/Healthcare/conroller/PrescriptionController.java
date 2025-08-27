package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.PrescriptionDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.PrescriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    private final PrescriptionService service;

    @PostMapping
    public ResponseEntity<PrescriptionDTO> createPrescription(@RequestBody PrescriptionDTO dto) {
        return ResponseEntity.ok(service.createPrescription(dto));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<PrescriptionDTO>> getPrescriptionsByPatientId(@PathVariable UUID patientId) {
        return ResponseEntity.ok(service.getPrescriptionsByPatientId(patientId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> getPrescriptionById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getPrescriptionById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> updatePrescription(@PathVariable UUID id, @RequestBody PrescriptionDTO dto) {
        return ResponseEntity.ok(service.updatePrescription(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PrescriptionDTO> patchPrescription(@PathVariable UUID id, @RequestBody PrescriptionDTO dto) {
        return ResponseEntity.ok(service.patchPrescription(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> ddeletePrescription(@PathVariable UUID id) {
        service.deletePrescription(id);
        return ResponseEntity.noContent().build();
    }
}

