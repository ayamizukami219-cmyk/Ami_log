import { apiGet } from "./client.js";

// ログイン中の会員の作品一覧の情報を取得する
export function getProjects() {
  return apiGet("/api/project");
}
