package com.glucosealerts.glucosealerts;

import com.glucosealerts.glucosealerts.Repository.UserRepository;
import com.glucosealerts.glucosealerts.entity.User;
import com.glucosealerts.glucosealerts.service.JwtService;
import com.glucosealerts.glucosealerts.service.ServiceImpl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private UserServiceImpl userServiceImpl;

    @Test
    void login_valid(){
        User user = new User();
        user.setEmail("fortnite@gmail.com");
        user.setPassword_hash(new BCryptPasswordEncoder().encode("BurgerGang"));

        when(userRepository.findByEmail("fortnite@gmail.com")).thenReturn(Optional.of(user));
        when(jwtService.createToken(user.getEmail())).thenReturn("jwt-token");

        String token = userServiceImpl.login("fortnite@gmail.com", "BurgerGang");
        assertEquals("jwt-token", token);
    }

    @Test
    void login_invalid() {
        User user = new User();
        user.setPassword_hash(new BCryptPasswordEncoder().encode("Fortnite"));
        when(userRepository.findByEmail("fortnite@gmail.com")).thenReturn(Optional.of(user));

        assertThrows(RuntimeException.class, () -> userServiceImpl.login("fortnite@gmail.com", "wrong_password"));
    }
}

