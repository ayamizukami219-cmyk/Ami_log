import { useState } from "react";
import { useNavigate } from "react-router";
import logo from "../assets/Ami_log-logo.jpg";

export default function ProjectListPage() {
  const navigate = useNavigate();
  const [loginId, setLoginId] = useState("");
  const [projects, setProjects] = useState([]);
  const [errorMessage, setErrorMessage] = useState("");

  return (
    <>
      <Header loginId={loginId} />
      <main className="container">
        <h1>
          <img src={logo} alt="Ami_log" />
        </h1>

        {errorMessage && <p className="error">{errorMessage}</p>}

        <button type="button">作品の追加</button>
      </main>
    </>
  );
}
