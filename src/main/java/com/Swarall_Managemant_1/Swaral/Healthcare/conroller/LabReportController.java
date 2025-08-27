package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.LabReportDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.LabReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/labreports")
@RequiredArgsConstructor
public class LabReportController {

    private final LabReportService service;

    @PostMapping
    public ResponseEntity<LabReportDTO> createLabReport(@RequestBody LabReportDTO dto) {
        return ResponseEntity.ok(service.createLabReport(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabReportDTO> getLabReportById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getLabReportById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<LabReportDTO>> getLabReportsByPatientId(@PathVariable UUID patientId) {
        return ResponseEntity.ok(service.getLabReportsByPatientId(patientId));
    }
    @GetMapping(path = "/child/{childId}")
    public List<List<LabReportDTO>> getLabReportsByChildtId(@PathVariable UUID childId){
        List<LabReportDTO> reports = service.getLabReportsByChildtId(childId);
        return (List<List<LabReportDTO>>) ResponseEntity.ok(childId);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LabReportDTO> updateLabReport(@PathVariable UUID id, @RequestBody LabReportDTO dto) {
        return ResponseEntity.ok(service.updateLabReport(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<LabReportDTO> patchLabReport(@PathVariable UUID id, @RequestBody LabReportDTO dto) {
        return ResponseEntity.ok(service.patchLabReport(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLabReport(@PathVariable UUID id) {
        service.deleteLabReport(id);
        return ResponseEntity.noContent().build();
    }
}

