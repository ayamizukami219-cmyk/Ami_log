import { useEffect, useState } from "react";
import { useNavigate } from "react-router";
import logo from "../assets/Ami_log-logo.jpg";
import { getProjects } from "../api/project.js";
import Header from "../components/Header.jsx";
import newButton from "../assets/Ami_log-NewButton.jpg";

export default function ProjectListPage() {
  const navigate = useNavigate();
  const [loginId] = useState("");
  const [projects, setProjects] = useState([]);
  const [errorMessage, setErrorMessage] = useState("");
  useEffect(() => {
    async function loadProjects() {
      try {
        const data = await getProjects();
        setProjects(data);
      } catch (error) {
        if (error.status === 401) {
          navigate("/login");
        } else {
          setErrorMessage("作品情報を取得できませんでした。");
        }
      }
    }
    loadProjects();
  }, [navigate]);

  return (
    <>
      <Header loginId={loginId} />
      <main className="container">
        <h1>
          <img src={logo} alt="Ami_log" className="main-logo" />
        </h1>

        {errorMessage && <p className="error">{errorMessage}</p>}
        <ul className="project-list">
          {projects.map((project) => (
            <li key={project.project_id} className="project-list-item">
              <button
                type="button"
                className="project-card"
                onClick={() => navigate(`/project/${project.project_id}`)}
              >
                <>
                  {project.project_image ? (
                    <img
                      src={project.project_image}
                      alt={project.project_name}
                      className="project-image"
                    />
                  ) : (
                    <p>画像なし</p>
                  )}
                  {project.project_name}
                </>
              </button>
            </li>
          ))}
        </ul>

        <button
          type="button"
          className="image-button"
          onClick={() => navigate("/project/new")}
        >
          <img src={newButton} alt="New project" className="new-button-image" />
        </button>
      </main>
    </>
  );
}
