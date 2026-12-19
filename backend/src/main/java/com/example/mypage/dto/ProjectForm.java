
package com.example.mypage.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 作品情報の登録と編集画面から送られてくる値（POST /api/project のリクエスト）
 */
public record ProjectForm(
        @JsonProperty("project_name")
        @NotBlank @Size(max = 20) String projectName,

        String materials,

        @JsonProperty("needle_type")
        String needleType,

        @JsonProperty("needle_size")
        String needleSize,

        String status,

        @Size(max = 300) String notes
) {
}
