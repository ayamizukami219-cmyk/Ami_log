package com.example.mypage.repository;

import java.util.List;

import com.example.mypage.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mypage.entity.Member;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByMember_LoginId(String loginId);
}
