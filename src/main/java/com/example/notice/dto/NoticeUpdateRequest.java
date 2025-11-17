package com.example.notice.dto;

import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 공지사항 수정 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeUpdateRequest {
    
    @Size(max = 200, message = "제목은 200자 이내여야 합니다")
    private String title;
    
    private String content;
    
    private Boolean isFixed;
}
