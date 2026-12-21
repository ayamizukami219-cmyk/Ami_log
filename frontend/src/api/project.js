import { apiGet, apiPostJson } from "./client.js";

// ログイン中の会員の作品一覧の情報を取得する
export function getProjects() {
  return apiGet("/api/project");
}

//新しい作品を登録する formは{project_name,materials,needle_type,needle_size,status,notes}
export function createProject(form) {
  return apiPostJson("/api/project", form);
}
