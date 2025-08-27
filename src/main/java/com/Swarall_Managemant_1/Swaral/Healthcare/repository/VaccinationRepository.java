package com.Swarall_Managemant_1.Swaral.Healthcare.repository;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Vaccination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface VaccinationRepository extends JpaRepository<Vaccination, UUID> {
    List<Vaccination> findByPatient_PatientId(UUID patientId);
    List<Vaccination> findByChild_ChildId(UUID childId);
}