package com.example.mypage.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ProjectImageResponse(
        @JsonProperty("project_id")
        Long projectId,

        @JsonProperty("project_image")
        String projectImage
) {
}