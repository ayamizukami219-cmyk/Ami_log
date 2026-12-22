import {
  apiGet,
  apiPostJson,
  apiPostMultipart,
  apiPutJson,
  apiDelete,
} from "./client.js";

// ログイン中の会員の作品一覧の情報を取得する
export function getProjects() {
  return apiGet("/api/project");
}

//指定した作品IDの詳細情報を取得する
export function getProject(projectId) {
  return apiGet(`/api/project/${projectId}`);
}

//新しい作品を登録する formは{project_name,materials,needle_type,needle_size,status,notes}
export function createProject(form) {
  return apiPostJson("/api/project", form);
}

// 登録した作品に画像をアップロードする
export function uploadProjectImage(projectId, file) {
  const formData = new FormData();
  formData.append("project_image", file);

  return apiPostMultipart(`/api/project/${projectId}/image`, formData);
}

// 登録済みの作品情報を更新する
export function updateProject(projectId, form) {
  return apiPutJson(`/api/project/${projectId}`, form);
}

//登録済みの作品の削除をする
export function deleteProject(projectId) {
  return apiDelete(`/api/project/${projectId}`);
}
