package com.glucosealerts.glucosealerts.controller;

import com.glucosealerts.glucosealerts.dto.ReadingRequest;
import com.glucosealerts.glucosealerts.entity.CustomUserDetails;
import com.glucosealerts.glucosealerts.service.GlucoseService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users/glucose")
public class GlucoseController {
    private final GlucoseService glucoseService;

    public GlucoseController(GlucoseService glucoseService) {
        this.glucoseService = glucoseService;
    }
    @PostMapping("/readings")
    public ResponseEntity<?> logReading(@RequestBody ReadingRequest request, @AuthenticationPrincipal CustomUserDetails userDetails) {
        glucoseService.LogReading(userDetails.getUsername(), request.getReading());
        return ResponseEntity.ok("Logged");
    }
}
