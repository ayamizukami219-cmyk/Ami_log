package com.example.mypage.controller;

import com.example.mypage.dto.ProjectForm;
import com.example.mypage.dto.ProjectImageResponse;
import com.example.mypage.entity.Project;
import com.example.mypage.service.ImageService;
import com.example.mypage.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import com.example.mypage.dto.ProjectResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

import java.util.List;

/**
 * ログイン中の会員の作品情報を表示API。
 */
@RestController
// このクラスの API はすべて /api/project から始まる。
// 各メソッドの @GetMapping・@PostMapping には、その続きだけを書く
@RequestMapping("/api/project")
public class ProjectController {

    private final ProjectService projectService;
    private final ImageService imageService;

    public ProjectController(ProjectService projectService, ImageService imageService) {
        this.projectService = projectService;
        this.imageService = imageService;
    }

    //GET /api/project/{project_id}
    //作品IDを指定して作品情報を取得する
    @GetMapping("/{project_id}")
    public ProjectResponse getProject(@PathVariable("project_id") Long projectId, @AuthenticationPrincipal UserDetails user) {
        Project project = projectService.getProject(
                projectId, user.getUsername());
        return ProjectResponse.from(project);
    }

    // GET /api/project
    @GetMapping
    public List<ProjectResponse> show(@AuthenticationPrincipal UserDetails user) {
        return projectService.getProjects(user.getUsername())
                .stream()
                .map(ProjectResponse::from)
                .toList();
    }

    // POST /api/project
    //ログイン中の会員の作品を登録する
    @PostMapping
    public ProjectResponse create(
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody ProjectForm form) {
        Project project = projectService.createProject(user.getUsername(), form);
        return ProjectResponse.from(project);
    }

    //PUT /api/project/{projectId}
    //作品情報を編集する
    @PutMapping("/{project_id}")
    public ProjectResponse update(
            @PathVariable("project_id") long projectId,
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody ProjectForm form) {

        Project project = projectService.updateProject(
                projectId, user.getUsername(), form);

        return ProjectResponse.from(project);
    }

    //DELETE /api/project/{project_id}
    //作品の削除
    @DeleteMapping("/{project_id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProject(@PathVariable("project_id") long projectId, @AuthenticationPrincipal UserDetails user) {
        projectService.deleteProject(projectId, user.getUsername());
    }

    // POST /api/project/{project_id}/image
    // 作品画像をアップロードする
    @PostMapping("/{project_id}/image")
    public ProjectImageResponse uploadImage(
            @PathVariable("project_id") long projectId,
            @AuthenticationPrincipal UserDetails user,
            @RequestParam("project_image") MultipartFile file
    ) throws IOException {

        // ① ログイン中の会員が所有する作品か確認する
        projectService.getProject(projectId, user.getUsername());

        // ② 画像ファイルを保存する
        String projectImage = imageService.saveImage(file);

        // ③ 保存した画像の場所を作品情報に登録する
        Project project = projectService.updateProjectImage(
                projectId, user.getUsername(), projectImage);

        // ④ 作品IDと画像の場所を返す
        return new ProjectImageResponse(
                project.getProjectId(),
                project.getProjectImage()
        );
    }

}
    // POST /api/member/update
    // @Valid を付けると、MemberForm に書いたルール（@NotBlank など）で入力値をチェックする。
    // ルールに違反していたら、このメソッドは呼ばれずに 400 エラーが返る
//    @PostMapping("/update")
//    public MemberResponse update(@AuthenticationPrincipal UserDetails user,
//                                 @Valid @RequestBody MemberForm form) {
//        return memberService.updateMemberInfo(user.getUsername(), form);
//    }
