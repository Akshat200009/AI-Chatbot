import React, { useEffect, useState } from "react";
import "./Sidebar.css";

function Sidebar({ setSelectedChat }) {
  const [conversations, setConversations] = useState([]);

  const email = "test@gmail.com";

  useEffect(() => {
    fetch(`http://localhost:8080/chat/conversations/${email}`)
      .then((res) => res.json())
      .then((data) => setConversations(data))
      .catch(() => setConversations([]));
  }, []);

  return (
    <div className="sidebar">
      <h2>Chats</h2>

      <button
        className="new-chat"
        onClick={() => setSelectedChat(null)}
      >
        + New Chat
      </button>

      {conversations.map((chat) => (
        <div
          key={chat.id}
          className="chat-item"
          onClick={() => setSelectedChat(chat.id)}
        >
          Chat #{chat.id}
        </div>
      ))}
    </div>
  );
}

export default Sidebar;