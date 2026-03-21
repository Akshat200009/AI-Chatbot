package com.chatbot.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chatbot.Repository.ConversationRepository;
import com.chatbot.Repository.MessageRepository;
import com.chatbot.entities.Conversation;
import com.chatbot.entities.Message;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ConversationRepository conversationRepository;

    @Autowired
    private MessageRepository messageRepository;

    // ✅ SAVE MESSAGE (DAY 11 READY)
    public Message saveMessage(String email, Message msg, Long conversationId) {

        Conversation convo;

        if (conversationId != null) {
            // 👉 use existing conversation
            convo = conversationRepository.findById(conversationId)
                    .orElseThrow(() -> new RuntimeException("Conversation not found"));
        } else {
            // 👉 create new conversation
            convo = new Conversation();
            convo.setUserEmail(email);
            convo = conversationRepository.save(convo);
        }

        msg.setConversation(convo);
        msg.setTimestamp(LocalDateTime.now());

        return messageRepository.save(msg);
    }

    // ✅ GET ALL MESSAGES BY EMAIL (DEFAULT CHAT)
    public List<Message> getMessagesByEmail(String email) {

        List<Conversation> conversations = conversationRepository.findByUserEmail(email);

        if (conversations.isEmpty()) {
            return new ArrayList<>();
        }

        // 👉 get latest conversation
        Conversation convo = conversations.get(conversations.size() - 1);

        List<Message> msgs = convo.getMessages();
        msgs.sort(Comparator.comparing(Message::getTimestamp));

        return msgs;
    }

    // ✅ GET MESSAGES BY CONVERSATION ID (FOR SIDEBAR CLICK)
    public List<Message> getMessagesByConversationId(Long id) {

        Conversation convo = conversationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Conversation not found"));

        List<Message> msgs = convo.getMessages();
        msgs.sort(Comparator.comparing(Message::getTimestamp));

        return msgs;
    }

    // ✅ GET ALL CONVERSATIONS (FOR SIDEBAR)
    public List<Conversation> getUserConversations(String email) {
        return conversationRepository.findByUserEmail(email);
    }
   
}