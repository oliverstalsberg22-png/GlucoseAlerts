package com.glucosealerts.glucosealerts.service.ServiceImpl;

import com.glucosealerts.glucosealerts.Repository.UserRepository;
import com.glucosealerts.glucosealerts.entity.User;
import com.glucosealerts.glucosealerts.service.JwtService;
import com.glucosealerts.glucosealerts.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;
@Service
public class UserServiceImpl implements UserService {
    private final BCryptPasswordEncoder passwordHasher = new BCryptPasswordEncoder();
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public UserServiceImpl(UserRepository userRepository ,JwtService jwtService) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public void register(String email, String password, String name, int age) {
        String password_hash = passwordHasher.encode(password);

        User user = new User();
        user.setEmail(email);
        user.setPassword_hash(password_hash);
        user.setName(name);
        user.setAge(age);

        userRepository.save(user);
    }

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        if (!passwordHasher.matches(password, user.getPassword_hash())) {
            throw new RuntimeException("Password does not match");
        }

        return jwtService.createToken(email);
    }

    public void updateLevels(String email, int highGlucose, int lowGlucose) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Could not find user"));
        user.setHighGlucose(highGlucose);
        user.setLowGlucose(lowGlucose);
        userRepository.save(user);
    }
}
