package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ChildDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.UUID;

public interface ChildService extends UserDetailsService {
    ChildDTO createChild(UUID parentId, ChildDTO dto);
    ChildDTO getChild(UUID id);
    List<ChildDTO> getByParent(UUID parentId);
    void deleteChild(UUID id);
}
