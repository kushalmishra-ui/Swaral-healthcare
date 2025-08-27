package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ReminderDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.ReminderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reminders")
@RequiredArgsConstructor
public class ReminderController {

    private final ReminderService service;

    @PostMapping
    public ResponseEntity<ReminderDTO> createReminder(@RequestBody ReminderDTO dto) {
        return ResponseEntity.ok(service.createReminder(dto));
    }

    @PostMapping("/default")
    public ResponseEntity<List<ReminderDTO>> getRemindersByPatientId(@RequestParam UUID patientId, @RequestParam UUID medicineId) {
        return ResponseEntity.ok(service.createDefaultReminders(patientId, medicineId));
    }

    @GetMapping("/medicine/{medicineId}")
    public ResponseEntity<List<ReminderDTO>> getRemindersByMedicineId(@PathVariable UUID medicineId) {
        return ResponseEntity.ok(service.getRemindersByMedicineId(medicineId));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<ReminderDTO>> getByPatient(@PathVariable UUID patientId) {
        return ResponseEntity.ok(service.getRemindersByPatientId(patientId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReminderDTO> getReminderById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getReminderById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReminderDTO> updateReminder(@PathVariable UUID id, @RequestBody ReminderDTO dto) {
        return ResponseEntity.ok(service.updateReminder(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ReminderDTO> patchReminder(@PathVariable UUID id, @RequestBody ReminderDTO dto) {
        return ResponseEntity.ok(service.patchReminder(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReminder(@PathVariable UUID id) {
        service.deleteReminder(id);
        return ResponseEntity.noContent().build();
    }



}
