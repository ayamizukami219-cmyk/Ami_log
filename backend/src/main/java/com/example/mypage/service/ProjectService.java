package com.example.mypage.service;


import java.time.LocalDateTime;
import java.util.List;

import com.example.mypage.dto.ProjectForm;
import com.example.mypage.entity.Member;
import com.example.mypage.repository.MemberRepository;
import com.example.mypage.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import com.example.mypage.entity.Project;

/**
 * 作品情報の取得を行う。
 */
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final MemberRepository memberRepository;

    public ProjectService(ProjectRepository projectRepository,
                          MemberRepository memberRepository) {
        this.projectRepository = projectRepository;
        this.memberRepository = memberRepository;
    }

    /**
     * ログイン ID で会員の作品一覧情報を取得する
     */
    public List<Project> getProjects(String loginId) {
        return projectRepository.findByMember_LoginId(loginId);
    }
    public Project getProject(long projectId, String loginId){
        return projectRepository.findByProjectIdAndMember_LoginId(projectId,loginId)
                .orElseThrow(() ->new IllegalStateException("作品が見つかりません"));
    }
    /**
     * 新しい　作品を登録する
     */
    public Project createProject(String loginId, ProjectForm form) {
        Member member = findMemberOrThrow(loginId);

        Project project = new Project();
        project.setMember(member);
        project.setProjectName(form.projectName());
        project.setMaterials(form.materials());
        project.setNeedleType(form.needleType());
        project.setNeedleSize(form.needleSize());
        project.setStatus(form.status());
        project.setNotes(form.notes());

        LocalDateTime now = LocalDateTime.now();
        project.setCreateDate(now);
        project.setUpdateDate(now);

        return projectRepository.save(project);
    }
    /**
     * 登録済みの作品情報を編集する
     */
    public Project updateProject(long projectId, String loginId, ProjectForm form) {
        Project project = getProject(projectId, loginId);
        project.setProjectName(form.projectName());
        project.setMaterials(form.materials());
        project.setNeedleType(form.needleType());
        project.setNeedleSize(form.needleSize());
        project.setStatus(form.status());
        project.setNotes(form.notes());
        LocalDateTime now = LocalDateTime.now();
        project.setUpdateDate(now);
        return projectRepository.save(project);

    }
    /**
     * 登録済みの作品を削除する
     */
    public void deleteProject(long projectId, String loginId) {
        Project project = getProject(projectId, loginId);

        projectRepository.delete(project);
    }
    /**
     * 登録済みの作品に画像を設定する
     */
    public Project updateProjectImage(long projectId, String loginId, String projectImage) {
        Project project = getProject(projectId, loginId);

        project.setProjectImage(projectImage);

        return projectRepository.save(project);
    }

    /**
     * ログインIDで会員を探す
     */
    private Member findMemberOrThrow(String loginId) {
        return memberRepository.findByLoginId(loginId)
                .orElseThrow(()-> new IllegalStateException("会員が見つかりません: " + loginId));


    }
}