package com.glucosealerts.glucosealerts.security;


import com.glucosealerts.glucosealerts.Repository.UserRepository;
import com.glucosealerts.glucosealerts.entity.CustomUserDetails;
import com.glucosealerts.glucosealerts.entity.User;
import com.glucosealerts.glucosealerts.service.JwtService;
import com.glucosealerts.glucosealerts.service.MyUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@Component
public class JwtAuthFilter extends OncePerRequestFilter {
    private JwtService jwtService;
    private UserRepository userRepository;
    private MyUserDetailsService myUserDetailsService;

    public JwtAuthFilter(JwtService jwtService, UserRepository userRepository, MyUserDetailsService myUserDetailsService ) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.myUserDetailsService = myUserDetailsService;
    }

    //allows me to verify each request
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        String token = authHeader.replace("Bearer ", "");
        if (!jwtService.validateToken(token)) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        //extractClaims extracts email. Just didn't feel like changing name
        String email = jwtService.extractClaims(token);
        UserDetails user = myUserDetailsService.loadUserByUsername(email);

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                user,
                null,
                user.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(authToken);
        filterChain.doFilter(request, response);
    }
}