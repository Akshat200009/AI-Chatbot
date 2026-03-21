package com.chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chatbot.Repository.MessageRepository;
import com.chatbot.entities.Message;

import java.util.List;

@RestController
@RequestMapping("/conversations")
public class ConversationController {

    @Autowired
    private MessageRepository messageRepository;

    // GET MESSAGE HISTORY
    @GetMapping("/{conversationId}/messages")
    public List<Message> getMessages(@PathVariable Long conversationId) {

        return messageRepository.findByConversationId(conversationId);
    }
}