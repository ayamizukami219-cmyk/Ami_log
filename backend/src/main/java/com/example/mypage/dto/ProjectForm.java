package com.example.mypage.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 作品情報の登録と編集画面から送られてくる値（POST /api/project のリクエスト）
 */
public record ProjectForm(
        @NotBlank @Size(max = 20) String projectName,
        String materials,
        String needleType,
        String needleSize,
        String status,
        @Size(max = 300) String notes)

{
}
