import { useEffect } from "react";
import api from "./service/api";

function App() {

  useEffect(() => {

    api.post("/auth/register", {
      email: "testuser100@gmail.com",
      password: "Test@123"
    })
    .then(res => {
      console.log("Registered:", res);
    })
    .catch(err => {
      console.error("Error:", err.response?.data);
    });

  }, []);

  return <h1>Retail Store App</h1>;
}

export default App;
