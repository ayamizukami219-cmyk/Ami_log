import { useEffect } from "react";
import { Navigate, Route, Routes, useLocation } from "react-router";
import LoginPage from "./pages/LoginPage.jsx";
import MemberPage from "./pages/MemberPage.jsx";
import ProjectListPage from "./pages/ProjectListPage.jsx";
import ProjectCreatePage from "./pages/ProjectCreatePage.jsx";
import ProjectDetailPage from "./pages/ProjectDetailPage.jsx";
import ProjectEditPage from "./pages/ProjectEditPage.jsx";

function ScrollToTop() {
  const { pathname } = useLocation();

  useEffect(() => {
    requestAnimationFrame(() => {
      window.scrollTo(0, 0);
    });
  }, [pathname]);

  return null;
}

// App.jsx には「どの URL でどの画面を表示するか」だけを書く
export default function App() {
  return (
    <>
      <ScrollToTop />
      <Routes>
        {/* トップ（/）を開いたら、会員情報の画面へ移動する */}
        <Route path="/" element={<Navigate to="/project" replace />} />
        <Route path="/login" element={<LoginPage />} />
        <Route path="/member" element={<MemberPage />} />
        <Route path="/project" element={<ProjectListPage />} />
        <Route path="/project/new" element={<ProjectCreatePage />} />
        <Route path="/project/:projectId" element={<ProjectDetailPage />} />
        <Route path="/project/:projectId/edit" element={<ProjectEditPage />} />
      </Routes>
    </>
  );
}
