package com.Swarall_Managemant_1.Swaral.Healthcare.repository;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Child;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;
import java.util.UUID;

import java.util.Optional;

public interface ChildRepository extends JpaRepository<Child, UUID> {
    List<Child> findByParentId(UUID parentId);
    Optional<Child> findByEmail(String email);  // ✅ Fix this
}

