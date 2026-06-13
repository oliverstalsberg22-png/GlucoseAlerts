package com.glucosealerts.glucosealerts.service;


import org.springframework.context.annotation.Bean;

import java.util.UUID;

public interface UserService {
    void register(String email, String password, String name, int age);
    String login(String email, String password);
    void updateLevels(String email, int highGlucose, int lowGlucose);
}
