
package com.example.mypage.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;


/**
 *作品（project テーブル）
 */
@Entity
@Table(name = "projects")
@Getter
@Setter
public class Project {

    /** 作品ID */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long projectId;

    /** 作品を登録した会員 */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="member_id",nullable=false)
    private Member member;

    /** 作品名 */
    @Column(nullable=false)
    private String projectName;


    /** 作品画像 */
    private String projectImage;


    /** 使用材料 */
    @Column(columnDefinition = "TEXT")
    private String materials;


    /** 使用針 */
    private String needleType;

    /** 使用針サイズ */
    private String needleSize;

    /** 製作状況 */
    private String status;


    /** メモ */
    @Column(columnDefinition = "TEXT")
    private String notes;

    /** 作成日時 */
    private LocalDateTime createDate;

    /** 更新日時 */
    private LocalDateTime updateDate;

}
