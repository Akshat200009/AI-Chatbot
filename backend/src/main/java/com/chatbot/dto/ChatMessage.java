package com.chatbot.dto;

public class ChatMessage {

	private String sender;
	private String content;
	private String token;
	private Long conversationId;


	public void setCoversationId(Long coversationId) {
		this.conversationId = coversationId;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public ChatMessage() {
	}

	public ChatMessage(String sender, String content) {
		this.sender = sender;
		this.content = content;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Long getConversationId() {
		// TODO Auto-generated method stub
		return conversationId;
	}
}