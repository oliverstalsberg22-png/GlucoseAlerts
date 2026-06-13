package com.glucosealerts.glucosealerts.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class GlucoseReading {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private int value;
    private Instant recordedAt;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
