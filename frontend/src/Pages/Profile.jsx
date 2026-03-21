import { useEffect, useState } from "react";
import API from "../Services/api";

function Profile() {

  const [user, setUser] = useState(null);

  useEffect(() => {

    const fetchProfile = async () => {

      try {

        const res = await API.get("/users/profile/1");

        setUser(res.data);

      } catch (error) {
        console.error(error);
      }

    };

    fetchProfile();

  }, []);

  return (
    <div>

      <h2>User Profile</h2>

      {user && (
        <div>
          <p>Name: {user.name}</p>
          <p>Email: {user.email}</p>
        </div>
      )}

    </div>
  );
}

export default Profile;