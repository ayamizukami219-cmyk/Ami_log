import { useState, useEffect } from "react";
import { useNavigate, useParams } from "react-router";
import Header from "../components/Header.jsx";
import backButton from "../assets/Ami-log-back-button.jpg";
import {
  getProject,
  updateProject,
  uploadProjectImage,
} from "../api/project.js";

export default function ProjectEditPage() {
  const navigate = useNavigate();
  const { projectId } = useParams();
  const [errorMessage, setErrorMessage] = useState("");
  const [projectName, setProjectName] = useState("");
  const [materials, setMaterials] = useState("");
  const [needleType, setNeedleType] = useState("");
  const [needleSize, setNeedleSize] = useState("");
  const [status, setStatus] = useState("");
  const [notes, setNotes] = useState("");
  const [projectImage, setProjectImage] = useState("");

  useEffect(() => {
    async function loadProject() {
      try {
        const data = await getProject(projectId);

        setProjectName(data.project_name);
        setMaterials(data.materials ?? "");
        setNeedleType(data.needle_type ?? "");
        setNeedleSize(data.needle_size ?? "");
        setStatus(data.status ?? "");
        setNotes(data.notes ?? "");
      } catch (error) {
        if (error.status === 401) {
          navigate(`/login`);
        } else {
          setErrorMessage("作品情報を取得できませんでした。");
        }
      }
    }

    loadProject();
  }, [projectId, navigate]);

  async function handleSubmit(event) {
    event.preventDefault();
    setErrorMessage("");

    try {
      await updateProject(projectId, {
        project_name: projectName,
        materials: materials,
        needle_type: needleType,
        needle_size: needleSize,
        status: status,
        notes: notes,
      });

      if (projectImage) {
        await uploadProjectImage(projectId, projectImage);
      }

      navigate(`/project/${projectId}`);
    } catch (error) {
      console.error("更新エラー：", error);

      if (error.status === 401) {
        setErrorMessage("ログインが必要です。ログインしてください。");
      } else if (error.status === 400) {
        setErrorMessage("入力内容を確認してください。");
      } else {
        setErrorMessage(
          "作品を更新できませんでした。時間をあけて再度お試しください。",
        );
      }
    }
  }

  return (
    <>
      <Header />
      <main className="container">
        <h2>Edit</h2>
        <form onSubmit={handleSubmit}>
          <label>
            作品名
            <input
              type="Text"
              value={projectName}
              onChange={(event) => setProjectName(event.target.value)}
              required
              maxLength={20}
            />
          </label>
          <label>
            <input
              type="file"
              accept="image/jpg,image/png,image/webp"
              onChange={(event) =>
                setProjectImage(event.target.files[0] ?? null)
              }
            />
          </label>
          <label>
            使用毛糸/色番/ロット/編み方など
            <input
              value={materials}
              onChange={(event) => setMaterials(event.target.value)}
              maxLength={50}
            ></input>
          </label>
          <label>
            使用針
            <select
              value={needleType}
              onChange={(event) => setNeedleType(event.target.value)}
            >
              <option value="">選択してください</option>
              <option value="かぎ針">かぎ針</option>
              <option value="棒針">棒針</option>
              <option value="レース">レース針</option>
              <option value="輪針">輪針</option>
            </select>
          </label>
          <label>
            使用サイズ
            <select
              value={needleSize}
              onChange={(event) => setNeedleSize(event.target.value)}
            >
              <option value="">選択してください</option>
              <option value="1">1号</option>
              <option value="2">2号</option>
              <option value="3">3号</option>
              <option value="4">4号</option>
              <option value="5">5号</option>
              <option value="6">6号</option>
              <option value="7">7号</option>
              <option value="8">8号</option>
              <option value="9">9号</option>
              <option value="10">10号</option>
              <option value="11">11号</option>
              <option value="12">12号</option>
              <option value="13">13号</option>
              <option value="14">14号</option>
              <option value="15">15号</option>
            </select>
          </label>
          <label>
            ステータス
            <select
              value={status}
              onChange={(event) => setStatus(event.target.value)}
            >
              <option value="作成中">作成中…</option>
              <option value="完成">完成</option>
            </select>
          </label>
          <label>
            memo
            <textarea
              value={notes}
              onChange={(event) => setNotes(event.target.value)}
              maxLength={300}
            />
          </label>
          {errorMessage && <p className="error">{errorMessage}</p>}
          <button type="submit">編集</button>
        </form>
        <button
          type="button"
          className="image-button"
          onClick={() => navigate("/project")}
        >
          <img
            src={backButton}
            alt="一覧に戻る"
            className="back-button-image"
          />
        </button>
      </main>
    </>
  );
}
