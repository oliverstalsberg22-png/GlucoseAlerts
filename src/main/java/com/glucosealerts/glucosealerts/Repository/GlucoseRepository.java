package com.glucosealerts.glucosealerts.Repository;

import com.glucosealerts.glucosealerts.entity.GlucoseReading;
import com.glucosealerts.glucosealerts.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface GlucoseRepository  extends JpaRepository<GlucoseReading, UUID> {
    Optional<GlucoseReading> findTopByUserOrderByRecordedAtDesc(User user);
}
