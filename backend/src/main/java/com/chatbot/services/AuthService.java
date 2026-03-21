package com.chatbot.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.chatbot.Repository.UserRepository;
import com.chatbot.entities.User;

@Service
public class AuthService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	// Register user
	public User register(User user) {

		user.setPassword(passwordEncoder.encode(user.getPassword()));

		return userRepository.save(user);
	}

	// Login user
	public Optional<User> login(String email, String password) {

		Optional<User> user = userRepository.findByEmail(email);

		if (user.isPresent() && passwordEncoder.matches(password, user.get().getPassword())) {

			return user;
		}

		return Optional.empty();
	}
}