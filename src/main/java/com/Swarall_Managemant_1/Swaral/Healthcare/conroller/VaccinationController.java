package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;

import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.VaccineType;
import com.Swarall_Managemant_1.Swaral.Healthcare.Filestorage.FileStorageServiceImpl;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.VaccinationDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.VaccinationService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vaccinations")
@RequiredArgsConstructor
public class VaccinationController {

    private final VaccinationService service;
    private final FileStorageServiceImpl fileStorageService;

    @PostMapping
    public ResponseEntity<VaccinationDTO> createVaccination(@RequestBody VaccinationDTO dto) {
        return ResponseEntity.ok(service.createVaccination(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VaccinationDTO> getVaccinationById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getVaccinationById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<VaccinationDTO>> getVaccinationsByPatientId(@PathVariable UUID patientId) {
        return ResponseEntity.ok(service.getVaccinationsByPatientId(patientId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VaccinationDTO> updateVaccination(@PathVariable UUID id, @RequestBody VaccinationDTO dto) {
        return ResponseEntity.ok(service.updateVaccination(id, dto));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<VaccinationDTO> patchVaccination(@PathVariable UUID id, @RequestBody VaccinationDTO dto) {
        return ResponseEntity.ok(service.patchVaccination(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVaccination(@PathVariable UUID id) {
        service.deleteVaccination(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ResponseEntity<VaccinationDTO> createWithFile(
            @RequestParam UUID patientID,
            @RequestParam String vaccineName,
            @RequestParam int doseNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateGiven,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate nextDueDate,
            @RequestParam(required = false) String notes,
            @RequestPart(required = false) MultipartFile proofFile
    ) throws Exception {
        String fileUrl = null;
        if (proofFile != null && !proofFile.isEmpty()) {
            fileUrl = fileStorageService.storeFile(proofFile);
        }
        VaccinationDTO dto = VaccinationDTO.builder()

                .vaccineName(VaccineType.valueOf(vaccineName))
                .doseNumber(doseNumber)
                .dateGiven(dateGiven)
                .nextDueDate(nextDueDate)
                .proofFileURL(fileUrl)
                .notes(notes)
                .build();
        return ResponseEntity.ok(service.createVaccination(dto));
    }

}

