package com.Swarall_Managemant_1.Swaral.Healthcare.repository;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.LabReport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface LabReportRepository extends JpaRepository<LabReport, UUID> {
    List<LabReport> findByChild_ChildId(UUID childId);
    List<LabReport> findByPatient_PatientId(UUID patientId);
}

