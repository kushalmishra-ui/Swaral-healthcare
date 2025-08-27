package com.Swarall_Managemant_1.Swaral.Healthcare.repository;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReminderRepository extends JpaRepository<Reminder, UUID> {

    List<Reminder> findByMedicineId(UUID medicineId);

    List<Reminder> findByPatientId(UUID patientId);
}
