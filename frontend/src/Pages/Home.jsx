import { useState } from "react";
import Navbar from "../Pages/Navbar";
import ChatWidget from "../components/ChatWidget";
import Chat from "./Chat";
import "./Home.css";

function Home() {
  const [isChatOpen, setIsChatOpen] = useState(false);

  return (
    <div>
      <Navbar />

      <div className="hero">
        <div className="hero-content">
          <h1>Transform Your Body 💪</h1>
          <p>Your AI-powered gym assistant</p>
        </div>
      </div>

      {/* ✅ SHOW ICON ONLY WHEN CHAT CLOSED */}
      {!isChatOpen && (
        <ChatWidget onClick={() => setIsChatOpen(true)} />
      )}

      {/* ✅ SHOW CHAT WHEN OPEN */}
      {isChatOpen && (
        <Chat onClose={() => setIsChatOpen(false)} />
      )}
    </div>
  );
}

export default Home;