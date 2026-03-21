import { useState } from "react";
import Chat from "../Pages/Chat";
import "./ChatWidget.css";

function ChatWidget() {
  const [open, setOpen] = useState(false);

  const toggleChat = () => {
    setOpen((prev) => !prev);
  };

  return (
    <>
      {/* ✅ Show icon ONLY when chat is CLOSED */}
      {!open && (
        <div className="chat-icon" onClick={toggleChat}>
          💬
        </div>
      )}

      {/* ✅ Show chat when OPEN */}
      {open && <Chat onClose={toggleChat} />}
    </>
  );
}

export default ChatWidget;