package com.chatbot.Repository;

import com.chatbot.entities.Message;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findByConversation_UserEmailOrderByTimestampAsc(String email);

	List<Message> findByConversationId(Long conversationId);

}