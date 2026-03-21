package com.chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chatbot.entities.User;
import com.chatbot.Repository.UserRepository;

import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // GET USER PROFILE
    @GetMapping("/profile/{id}")
    public User getUserProfile(@PathVariable Long id) {

        Optional<User> user = userRepository.findById(id);

        return user.orElse(null);
    }
}