package com.chatbot.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chatbot.entities.User;
import com.chatbot.security.JwtUtil;
import com.chatbot.services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public User register(@RequestBody User user) {

        return authService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        Optional<User> existingUser =
                authService.login(user.getEmail(), user.getPassword());

        if(existingUser.isPresent()) {

            return jwtUtil.generateToken(existingUser.get().getEmail());
        }

        return "Invalid credentials";
    }
}
