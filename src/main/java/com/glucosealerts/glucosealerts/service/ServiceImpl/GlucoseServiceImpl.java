package com.glucosealerts.glucosealerts.service.ServiceImpl;

import com.glucosealerts.glucosealerts.Repository.GlucoseRepository;
import com.glucosealerts.glucosealerts.Repository.UserRepository;
import com.glucosealerts.glucosealerts.entity.EmergencyContact;
import com.glucosealerts.glucosealerts.entity.GlucoseReading;
import com.glucosealerts.glucosealerts.entity.User;
import com.glucosealerts.glucosealerts.service.GlucoseService;
import com.glucosealerts.glucosealerts.service.NotificationService;
import lombok.Data;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.Instant;
import java.util.UUID;

@Service
public class GlucoseServiceImpl implements GlucoseService {
    private final UserRepository userRepository;
    private final NotificationService notificationService;
    private final GlucoseRepository glucoseRepository;

    public GlucoseServiceImpl(UserRepository userRepository, NotificationService notificationService, GlucoseRepository glucoseRepository) {
        this.userRepository = userRepository;
        this.notificationService = notificationService;
        this.glucoseRepository = glucoseRepository;
    }
    @Scheduled(fixedDelay = 300000)
    public void ScanAll() {
        Pageable pageable = PageRequest.of(0, 100);
        Page<User> page;
        do{
            page = userRepository.findAll(pageable);
            page.getContent().parallelStream().forEach(this::checkScan);
            pageable = pageable.next();
        }while (page.hasNext());
    }

    private void checkScan(User user) {
        GlucoseReading reading = glucoseRepository.findTopByUserOrderByRecordedAtDesc(user).orElseThrow(() -> new RuntimeException("could not find user"));

        if(user.getHighGlucose() > reading.getValue() || user.getLowGlucose() < reading.getValue()) {
            String reason = reading.getValue() > user.getHighGlucose() ? "HIGH": "LOW";
            for(EmergencyContact emergencyContact : user.getEmergencyContacts()) {
                notificationService.sendAlert(emergencyContact, reading, reason);
            }

        }
    }

    public void LogReading(String email, int value) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Could not find user"));
        GlucoseReading reading = new GlucoseReading();
        reading.setValue(value);
        reading.setUser(user);
        reading.setRecordedAt(Instant.now());
        glucoseRepository.save(reading);
    }
}
