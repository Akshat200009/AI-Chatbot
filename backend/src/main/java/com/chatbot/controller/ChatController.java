package com.chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.chatbot.dto.ChatMessage;
import com.chatbot.entities.Conversation;
import com.chatbot.entities.Message;
import com.chatbot.security.JwtUtil;
import com.chatbot.services.AIService;
import com.chatbot.services.ChatService;
import com.chatbot.services.GymResponseService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
public class ChatController {

	@Autowired
	private SimpMessagingTemplate messagingTemplate;

	@Autowired
	private AIService aiService;

	@Autowired
	private ChatService chatService;

	@Autowired
	private JwtUtil jwtUtil;

	@MessageMapping("/sendMessage")
	public void sendMessage(ChatMessage message) {

		String token = message.getToken();
		String email = jwtUtil.extractUsername(token.substring(7));

		Message userMsg = new Message();
		userMsg.setSender("User");
		userMsg.setContent(message.getContent());
		userMsg.setTimestamp(LocalDateTime.now());

		chatService.saveMessage(email, userMsg, message.getConversationId());
		messagingTemplate.convertAndSend("/topic/messages", message);

		String response = aiService.getResponse(message.getContent());

		ChatMessage botMessage = new ChatMessage();
		botMessage.setSender("Bot");
		botMessage.setContent(response);

		Message botMsg = new Message();
		botMsg.setSender("Bot");
		botMsg.setContent(response);
		botMsg.setTimestamp(LocalDateTime.now());

		chatService.saveMessage(email, botMsg, message.getConversationId());
		messagingTemplate.convertAndSend("/topic/messages", botMessage);
	}

	@GetMapping("/history/{email}")
	public List<Message> getChatHistory(@PathVariable String email) {
		return chatService.getMessagesByEmail(email);
	}
	
	@GetMapping("/conversations/{email}")
	public List<Conversation> getUserConversations(@PathVariable String email) {
	    return chatService.getUserConversations(email);
	}
}