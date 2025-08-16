package com.jwt.auth.example.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jwt.auth.example.entity.UserInfo;
import com.jwt.auth.example.repository.UserInfoRepo;
import com.jwt.auth.example.service.CustomUserDetailsService;
import com.jwt.auth.example.service.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private CustomUserDetailsService userDetailsService;
    @Autowired
    private UserInfoRepo userInfo;
    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/register")
    public String register(@RequestBody UserInfo user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userInfo.save(user);
        return "User registered successfully!";
    }

    @PostMapping("/login")
    public String login(@RequestBody Map<String, String> loginData) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginData.get("username"), loginData.get("password"))
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(loginData.get("username"));
        return jwtUtil.generateToken(userDetails);
    }
}

