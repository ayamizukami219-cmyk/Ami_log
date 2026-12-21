import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router";
import Header from "../components/Header";
import { getProject } from "../api/project.js;";

export default function ProjectDetailPage() {
  const navigate = useNavigate();
  const { projectId } = useParams();
  const [project, setProject] = useState(null);
  const [errorMessage, setErrorMessage] = useState("");

  useEffect(() => {
    async function loadProject() {
      try {
        const data = await getProject(projectId);
        setProject(data);
      } catch (error) {
        if (error.status === 401) {
          navigate("/login");
        } else {
          setErrorMessage("作品情報取得できませんでした。");
        }
      }
    }
    loadProject();
  }, [projectId, navigate]);

  return (
    <>
      <Header />
      <main className="container">
        {errorMessage && <p className="error">{errorMessage}</p>}
        {project && <h3>{project.project_name}</h3>}
      </main>
    </>
  );
}
