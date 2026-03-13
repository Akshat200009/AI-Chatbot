package com.chatbot.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Message {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long mID;
	@Column
	private String content;
	@Column
	private String sender;
	@Column
	private LocalDateTime timestamp;

	public Message(long mID, String content, String sender, LocalDateTime timestamp) {
		super();
		this.mID = mID;
		this.content = content;
		this.sender = sender;
		this.timestamp = timestamp;
	}

	public long getmID() {
		return mID;
	}

	public void setmID(long mID) {
		this.mID = mID;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public LocalDateTime getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
}
