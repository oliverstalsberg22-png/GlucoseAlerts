package com.glucosealerts.glucosealerts.service;

import com.glucosealerts.glucosealerts.entity.GlucoseReading;
import com.glucosealerts.glucosealerts.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GlucoseService {
    void LogReading(String email, int value);
    void ScanAll();
}
