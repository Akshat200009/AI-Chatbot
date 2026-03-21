import React, { useState } from "react";
import Sidebar from "../components/Sidebar";
import Chat from "./Chat";
import "./ChatPage.css";

function ChatPage() {
  const [selectedChat, setSelectedChat] = useState(null);

  return (
    <div className="chat-page">
      <Sidebar setSelectedChat={setSelectedChat} />
      <Chat selectedChat={selectedChat} />
    </div>
  );
}

export default ChatPage;