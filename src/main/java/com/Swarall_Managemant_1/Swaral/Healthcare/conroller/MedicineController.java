package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.MedicineDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.MedicineService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService service;

    @PostMapping
    public ResponseEntity<MedicineDTO> createMedicine(@RequestBody MedicineDTO dto) {
        return ResponseEntity.ok(service.createMedicine(dto));
    }

    @GetMapping("/prescription/{prescriptionId}")
    public ResponseEntity<List<MedicineDTO>> getMedicinesByPrescriptionId(@PathVariable UUID prescriptionId) {
        return ResponseEntity.ok(service.getMedicinesByPrescriptionId(prescriptionId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MedicineDTO> getMedicineById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getMedicineById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MedicineDTO> updateMedicine(@PathVariable UUID id, @RequestBody MedicineDTO dto) {
        return ResponseEntity.ok(service.updateMedicine(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MedicineDTO> patchMedicine(@PathVariable UUID id, @RequestBody MedicineDTO dto) {
        return ResponseEntity.ok(service.patchMedicine(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable UUID id) {
        service.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }
}

