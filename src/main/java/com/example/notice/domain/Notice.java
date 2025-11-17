package com.example.notice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 공지사항 엔티티
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notice {
    private Long id;                    // 공지사항 ID
    private String title;               // 제목
    private String content;             // 내용
    private String author;              // 작성자
    private Integer viewCount;          // 조회수
    private Boolean isFixed;            // 상단 고정 여부
    private LocalDateTime createdAt;    // 생성일시
    private LocalDateTime updatedAt;    // 수정일시
}
