package com.glucosealerts.glucosealerts.controller;

import com.glucosealerts.glucosealerts.dto.LoginRequest;
import com.glucosealerts.glucosealerts.dto.RegisterRequest;
import com.glucosealerts.glucosealerts.dto.updateLevelRequest;
import com.glucosealerts.glucosealerts.entity.CustomUserDetails;
import com.glucosealerts.glucosealerts.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        userService.register(request.getEmail(), request.getPassword(), request.getName(), request.getAge());
        return ResponseEntity.ok("registered");
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        String token = userService.login(request.getEmail(), request.getPassword());
        return ResponseEntity.ok(token);
    }
    @PutMapping("/levels")
    public ResponseEntity<?> updateLevels(@RequestBody updateLevelRequest request, @AuthenticationPrincipal CustomUserDetails userDetails) {
        //getUsername returns email
        userService.updateLevels(userDetails.getUsername(), request.getHighGlucose(), request.getLowGlucose());
        return ResponseEntity.ok("Updated");
    }

}
