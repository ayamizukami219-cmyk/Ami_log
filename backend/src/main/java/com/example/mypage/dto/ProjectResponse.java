package com.example.mypage.dto;

import com.example.mypage.entity.Project;

import java.time.LocalDateTime;

public record ProjectResponse(
        Long project_id,
        String project_name,
        String project_image,
        String materials,
        String needle_type,
        String needle_size,
        String status,
        String notes,
        LocalDateTime create_date,
        LocalDateTime update_date
) {
  public static ProjectResponse from(Project project) {
      return new ProjectResponse(
              project.getProjectId(),
              project.getProjectName(),
              project.getProjectImage(),
              project.getMaterials(),
              project.getNeedleType(),
              project.getNeedleSize(),
              project.getStatus(),
              project.getNotes(),
              project.getCreateDate(),
              project.getUpdateDate()
      );
  }
}
