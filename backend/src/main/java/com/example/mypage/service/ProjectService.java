package com.example.mypage.service;


import java.util.List;

import com.example.mypage.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import com.example.mypage.entity.Project;

/**
 * 作品情報の取得を行う。
 */
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    /**
     * ログイン ID で会員の作品一覧情報を取得する
     */
    public List<Project> getProjects(String loginId) {
        return projectRepository.findByMember_LoginId(loginId);
    }
}
