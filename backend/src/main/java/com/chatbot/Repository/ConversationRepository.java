package com.chatbot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.chatbot.entities.Conversation;

import java.util.List;
import java.util.Optional;

public interface ConversationRepository extends JpaRepository<Conversation, Long> {

    List<Conversation> findByUserEmail(String userEmail);
}