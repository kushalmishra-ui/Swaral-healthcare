package com.Swarall_Managemant_1.Swaral.Healthcare.service;

import com.Swarall_Managemant_1.Swaral.Healthcare.Entity.Reminder;
import com.Swarall_Managemant_1.Swaral.Healthcare.Enum.ReminderRepeatType;
import com.Swarall_Managemant_1.Swaral.Healthcare.ExceptionHandler.ReminderResourceNotFoundException;
import com.Swarall_Managemant_1.Swaral.Healthcare.dto.ReminderDTO;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.MedicineRepository;
import com.Swarall_Managemant_1.Swaral.Healthcare.repository.ReminderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReminderServiceImpl implements ReminderService {

    private final ReminderRepository repository;
    private final MedicineRepository medicineRepository;

    @Override
    public ReminderDTO createReminder(ReminderDTO dto) {
        Reminder reminder = Reminder.builder()
                .patientId(dto.getPatientId())
                .medicineId(dto.getMedicineId())
                .time(dto.getTime())
                .repeat(dto.getRepeat())
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .build();

        return mapToDTO(repository.save(reminder));
    }

    @Override
    public List<ReminderDTO> getRemindersByMedicineId(UUID medicineId) {
        return repository.findByMedicineId(medicineId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReminderDTO> getRemindersByPatientId(UUID patientId) {
        return repository.findByPatientId(patientId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ReminderDTO getReminderById(UUID id) {
        Reminder reminder = repository.findById(id)
                .orElseThrow(() -> new ReminderResourceNotFoundException("Reminder not found with ID: " + id));
        return mapToDTO(reminder);
    }

    @Override
    public ReminderDTO updateReminder(UUID id, ReminderDTO dto) {
        Reminder reminder = repository.findById(id)
                .orElseThrow(() -> new ReminderResourceNotFoundException("Reminder not found with ID: " + id));

        reminder.setTime(dto.getTime());
        reminder.setRepeat(dto.getRepeat());
        reminder.setStartDate(dto.getStartDate());
        reminder.setEndDate(dto.getEndDate());

        return mapToDTO(repository.save(reminder));
    }

    @Override
    public ReminderDTO patchReminder(UUID id, ReminderDTO dto) {
        Reminder reminder = repository.findById(id)
                .orElseThrow(() -> new ReminderResourceNotFoundException("Reminder not found with ID: " + id));

        if (dto.getTime() != null) reminder.setTime(dto.getTime());
        if (dto.getRepeat() != null) reminder.setRepeat(dto.getRepeat());
        if (dto.getStartDate() != null) reminder.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) reminder.setEndDate(dto.getEndDate());

        return mapToDTO(repository.save(reminder));
    }

    @Override
    public void deleteReminder(UUID id) {
        if (!repository.existsById(id)) {
            throw new ReminderResourceNotFoundException("Reminder not found with ID: " + id);
        }
        repository.deleteById(id);
    }

    @Override
    public List<ReminderDTO> createDefaultReminders(UUID patientId, UUID medicineId) {
        LocalDate today = LocalDate.now();
        List<Reminder> reminders = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            reminders.add(Reminder.builder()
                    .medicineId(medicineId)
                    .patientId(patientId)
                    .time(LocalTime.of(8, 0).plusMinutes(i * 5))
                    .repeat(ReminderRepeatType.DAILY.name())  // Only one enum value per reminder
                    .startDate(today)
                    .endDate(today.plusDays(5))
                    .build());
        }

        return repository.saveAll(reminders).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private ReminderDTO mapToDTO(Reminder r) {
        return ReminderDTO.builder()
                .reminderId(r.getReminderId())
                .medicineId(r.getMedicineId())
                .patientId(r.getPatientId())
                .time(r.getTime())
                .repeat(r.getRepeat())
                .startDate(r.getStartDate())
                .endDate(r.getEndDate())
                .build();
    }
}
