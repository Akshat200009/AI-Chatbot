import React, { useEffect, useState, useRef } from "react";
import "./Chat.css";
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";

function Chat({ onClose }) {
  const [messages, setMessages] = useState([]);
  const [input, setInput] = useState("");
  const [loading, setLoading] = useState(false);
  const [stompClient, setStompClient] = useState(null);

  const chatEndRef = useRef(null);

  const userEmail = "test@gmail.com"; // 🔥 later dynamic
  const token = "Bearer " + localStorage.getItem("token");

  // ✅ Load old messages
  useEffect(() => {
    fetch(`http://localhost:8080/chat/history/${userEmail}`)
      .then((res) => res.json())
      .then((data) => {
        if (Array.isArray(data)) {
          setMessages(data);
        } else {
          setMessages([]);
        }
      })
      .catch(() => setMessages([]));
  }, []);

  // ✅ WebSocket connection
  useEffect(() => {
    const socket = new SockJS("http://localhost:8080/ws");

    const client = new Client({
      webSocketFactory: () => socket,
      onConnect: () => {
        console.log("✅ Connected");

        client.subscribe("/topic/messages", (message) => {
          const msg = JSON.parse(message.body);

          setMessages((prev) => [...prev, msg]);
          setLoading(false);
        });
      },
      onStompError: (frame) => {
        console.error("WebSocket error:", frame);
      },
    });

    client.activate();
    setStompClient(client);

    return () => client.deactivate();
  }, []);

  // ✅ Auto scroll
  useEffect(() => {
    chatEndRef.current?.scrollIntoView({ behavior: "smooth" });
  }, [messages]);

  // ✅ Send message
  const sendMessage = () => {
    if (!input.trim() || !stompClient) return;

    const message = {
      content: input,
      sender: "User",
      token: token,
    };

    setLoading(true);

    stompClient.publish({
      destination: "/app/sendMessage",
      body: JSON.stringify(message),
    });

    setInput("");
  };

  return (
    <div className="chat-container">
      {/* HEADER */}
      <div className="chat-header">
        Gym AI 🤖
        <span className="close-btn" onClick={onClose}>
          ✖
        </span>
      </div>

      {/* CHAT MESSAGES */}
      <div className="chat-box">
        {messages.map((msg, index) => (
          <div
            key={index}
            className={
              msg.sender === "User"
                ? "message user"
                : "message bot"
            }
          >
            {msg.content}
          </div>
        ))}

        {/* Typing */}
        {loading && <div className="message bot">Typing...</div>}

        <div ref={chatEndRef}></div>
      </div>

      {/* INPUT */}
      <div className="input-box">
        <input
          type="text"
          placeholder="Type your message..."
          value={input}
          onChange={(e) => setInput(e.target.value)}
          onKeyDown={(e) => e.key === "Enter" && sendMessage()}
        />

        <button onClick={sendMessage}>Send</button>
      </div>
    </div>
  );
}

export default Chat;