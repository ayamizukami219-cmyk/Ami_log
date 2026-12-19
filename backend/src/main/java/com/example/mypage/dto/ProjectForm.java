package com.example.mypage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 作品情報の登録と編集画面から送られてくる値（POST /api/project のリクエスト）
 */
public record ProjectForm(
        @NotBlank @Size(max = 20) String project_name,
        String materials,
        String needle_type,
        String needle_size,
        String Status,
        @Size(max = 300) String notes)

{
}
