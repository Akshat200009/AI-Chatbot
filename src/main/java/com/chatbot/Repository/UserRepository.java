package com.chatbot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chatbot.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{

}
