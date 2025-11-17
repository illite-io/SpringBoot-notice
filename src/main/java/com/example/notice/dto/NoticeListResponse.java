package com.example.notice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 페이징된 공지사항 목록 응답 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeListResponse {
    private List<NoticeResponse> notices;
    private int currentPage;
    private int pageSize;
    private long totalCount;
    private int totalPages;
}
