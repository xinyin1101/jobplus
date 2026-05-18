package com.jobplus.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 简历实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "resumes")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(length = 50)
    private String realName;

    @Column(length = 10)
    private String gender;

    @Column
    private LocalDate birthDate;

    @Column(length = 20)
    private String phone;

    @Column(length = 100)
    private String email;

    @Column(length = 200)
    private String address;

    @Column(length = 50)
    private String city;

    @Column(length = 20)
    private String workExperience;

    @Column(length = 50)
    private String education;

    @Column(length = 100)
    private String school;

    @Column(length = 50)
    private String major;

    @Column(columnDefinition = "TEXT")
    private String selfEvaluation;

    @Column(columnDefinition = "TEXT")
    private String workHistory;

    @Column(columnDefinition = "TEXT")
    private String projectExperience;

    @Column(length = 500)
    private String skills;

    @Column(length = 200)
    private String expectedPosition;

    @Column(length = 50)
    private String expectedCity;

    @Column(length = 50)
    private String expectedSalary;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private ResumeStatus status;

    @Column(name = "is_default")
    private Boolean isDefault;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = ResumeStatus.PUBLIC;
        }
        if (isDefault == null) {
            isDefault = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum ResumeStatus {
        PUBLIC,     // 公开
        PRIVATE,    // 私密
        DELIVERED   // 已投递
    }
}
