import { useNavigate } from "react-router-dom";
import "./Navbar.css";

function Navbar() {

  const navigate = useNavigate();

  return (
    <div className="navbar">

      <div className="logo">Gym AI 💪</div>

      <div className="nav-links">
        <span onClick={() => navigate("/")}>Home</span>
        <span>About</span>
        <span onClick={() => navigate("/login")}>Login</span>
        <span onClick={() => navigate("/register")}>Signup</span>
      </div>

    </div>
  );
}

export default Navbar;