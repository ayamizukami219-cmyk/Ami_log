import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router";
import Header from "../components/Header";
import { getProject, deleteProject } from "../api/project.js";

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

  async function handleDelete() {
    const confirmed = window.confirm("作品を削除してもよろしいですか？");

    if (!confirmed) {
      return;
    }
    try {
      await deleteProject(projectId);
      navigate("/project");
    } catch (error) {
      if (error.status === 401) {
        navigate("/login");
      } else {
        setErrorMessage("作品を削除できませんでした。");
      }
    }
  }

  return (
    <>
      <Header />
      <main className="container">
        {errorMessage && <p className="error">{errorMessage}</p>}
        {project && (
          <h3>
            {project.project_name}({project.status})
          </h3>
        )}
        {project && project.project_image && (
          <img src={project.project_image} alt={project.project_name} />
        )}
        {project && (
          <>
            <p>使用毛糸/色番/ロット/編み方など：{project.materials}</p>
            <p>針の種類：{project.needle_type}</p>
            <p>使用号数：{project.needle_size}</p>
            <p>memo:{project.notes}</p>
            <button onClick={() => navigate(`/project/${projectId}/edit`)}>
              Edit
            </button>
            <button onClick={handleDelete}>DELETE</button>
          </>
        )}
      </main>
    </>
  );
}
