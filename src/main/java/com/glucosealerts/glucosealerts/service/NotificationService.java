package com.glucosealerts.glucosealerts.service;

import com.glucosealerts.glucosealerts.entity.EmergencyContact;
import com.glucosealerts.glucosealerts.entity.GlucoseReading;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.Instant;
@Component
public class NotificationService {
    private final JavaMailSender javaMailSender;

    public NotificationService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void sendAlert(EmergencyContact emergencyContact, GlucoseReading reading, String reason) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(emergencyContact.getEmail());
        message.setSubject("Glucose Alert!");
        message.setText(reason + "Alert!, Glucose Level: " + reading.getValue());
        message.setSentDate(Date.from(Instant.now()));
        javaMailSender.send(message);
    }
}
