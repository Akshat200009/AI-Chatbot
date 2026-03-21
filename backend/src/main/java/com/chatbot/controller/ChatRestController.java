package com.chatbot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chatbot.entities.Conversation;
import com.chatbot.entities.Message;
import com.chatbot.services.ChatService;

import java.util.List;

@RestController
@RequestMapping("/chat")
@CrossOrigin
public class ChatRestController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/history/{email}")
    public List<Message> getChat(@PathVariable String email) {
        return chatService.getMessagesByEmail(email);
    }
    @GetMapping("/conversations/{email}")
    public List<Conversation> getUserConversations(@PathVariable String email) {
        return chatService.getUserConversations(email);
    }
    
}