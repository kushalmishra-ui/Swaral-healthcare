package com.Swarall_Managemant_1.Swaral.Healthcare.service;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ReminderDTO;
import java.util.List;
import java.util.UUID;
public interface ReminderService {
    ReminderDTO createReminder(ReminderDTO dto);
    List<ReminderDTO> getRemindersByMedicineId(UUID medicineId);
    List<ReminderDTO> getRemindersByPatientId(UUID patientId);
    ReminderDTO getReminderById(UUID id);
    ReminderDTO updateReminder(UUID id, ReminderDTO dto);
    ReminderDTO patchReminder(UUID id, ReminderDTO dto);
    void deleteReminder(UUID id);

    List<ReminderDTO> createDefaultReminders(UUID patientId, UUID medicineId);
}

