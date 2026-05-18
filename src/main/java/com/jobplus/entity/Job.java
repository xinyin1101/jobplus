package com.jobplus.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 职位实体类
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "jobs")
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 50)
    private String category;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 500)
    private String requirements;

    @Column(precision = 10, scale = 2)
    private BigDecimal minSalary;

    @Column(precision = 10, scale = 2)
    private BigDecimal maxSalary;

    @Column(length = 50)
    private String salaryRange;

    @Column(length = 50)
    private String workType;

    @Column(length = 50)
    private String experience;

    @Column(length = 50)
    private String education;

    @Column(length = 50)
    private String city;

    @Column(length = 200)
    private String address;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private JobStatus status;

    @Column(name = "deadline")
    private LocalDate deadline;

    @Column(name = "view_count")
    private Integer viewCount;

    @Column(name = "apply_count")
    private Integer applyCount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (status == null) {
            status = JobStatus.ACTIVE;
        }
        if (viewCount == null) {
            viewCount = 0;
        }
        if (applyCount == null) {
            applyCount = 0;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum JobStatus {
        ACTIVE,     // 招聘中
        INACTIVE,   // 已暂停
        CLOSED,     // 已结束
        DELETED     // 已删除
    }
}
