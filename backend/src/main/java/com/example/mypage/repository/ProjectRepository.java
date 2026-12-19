package com.example.mypage.repository;

import java.util.List;
import java.util.Optional;

import com.example.mypage.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByMember_LoginId(String loginId);
    Optional<Project>findByProjectIdAndMember_LoginId(Long projectId,String loginId);
}
