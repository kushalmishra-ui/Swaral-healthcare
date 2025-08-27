package com.Swarall_Managemant_1.Swaral.Healthcare.conroller;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ChildDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.service.ChildService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/children")
@RequiredArgsConstructor
public class ChildController {

    private final ChildService service;

    @PostMapping("/{parentId}")
    public ResponseEntity<ChildDTO> create(@PathVariable UUID parentId,
                                           @RequestBody ChildDTO dto) {
        return ResponseEntity.status(201).body(service.createChild(parentId, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChildDTO> get(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getChild(id));
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<List<ChildDTO>> getByParent(@PathVariable UUID parentId) {
        return ResponseEntity.ok(service.getByParent(parentId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        service.deleteChild(id);
        return ResponseEntity.noContent().build();
    }
}
