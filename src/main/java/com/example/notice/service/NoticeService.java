package com.example.notice.service;

import com.example.notice.domain.Notice;
import com.example.notice.dto.*;
import com.example.notice.mapper.NoticeMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 공지사항 서비스
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class NoticeService {

    private final NoticeMapper noticeMapper;

    /**
     * 공지사항 생성
     */
    @Transactional
    public NoticeResponse createNotice(NoticeCreateRequest request) {
        Notice notice = Notice.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .author(request.getAuthor())
                .isFixed(request.getIsFixed())
                .build();

        noticeMapper.insertNotice(notice);
        return convertToResponse(notice);
    }

    /**
     * 공지사항 상세 조회 (조회수 증가)
     */
    @Transactional
    public NoticeResponse getNotice(Long id) {
        Notice notice = noticeMapper.selectNoticeById(id);
        if (notice == null) {
            throw new IllegalArgumentException("공지사항을 찾을 수 없습니다. ID: " + id);
        }

        // 조회수 증가
        noticeMapper.incrementViewCount(id);
        notice.setViewCount(notice.getViewCount() + 1);

        return convertToResponse(notice);
    }

    /**
     * 공지사항 목록 조회 (페이징)
     */
    public NoticeListResponse getNoticeList(int page, int pageSize) {
        if (page < 1) page = 1;
        if (pageSize < 1) pageSize = 10;

        int offset = (page - 1) * pageSize;
        
        List<Notice> notices = noticeMapper.selectNoticeList(offset, pageSize);
        long totalCount = noticeMapper.countNotices();
        int totalPages = (int) Math.ceil((double) totalCount / pageSize);

        List<NoticeResponse> noticeResponses = notices.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());

        return NoticeListResponse.builder()
                .notices(noticeResponses)
                .currentPage(page)
                .pageSize(pageSize)
                .totalCount(totalCount)
                .totalPages(totalPages)
                .build();
    }

    /**
     * 고정된 공지사항 목록 조회
     */
    public List<NoticeResponse> getFixedNotices() {
        List<Notice> notices = noticeMapper.selectFixedNotices();
        return notices.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 공지사항 수정
     */
    @Transactional
    public NoticeResponse updateNotice(Long id, NoticeUpdateRequest request) {
        Notice existingNotice = noticeMapper.selectNoticeById(id);
        if (existingNotice == null) {
            throw new IllegalArgumentException("공지사항을 찾을 수 없습니다. ID: " + id);
        }

        Notice notice = Notice.builder()
                .id(id)
                .title(request.getTitle())
                .content(request.getContent())
                .isFixed(request.getIsFixed())
                .build();

        int updated = noticeMapper.updateNotice(notice);
        if (updated == 0) {
            throw new IllegalStateException("공지사항 수정에 실패했습니다.");
        }

        Notice updatedNotice = noticeMapper.selectNoticeById(id);
        return convertToResponse(updatedNotice);
    }

    /**
     * 공지사항 삭제
     */
    @Transactional
    public void deleteNotice(Long id) {
        Notice notice = noticeMapper.selectNoticeById(id);
        if (notice == null) {
            throw new IllegalArgumentException("공지사항을 찾을 수 없습니다. ID: " + id);
        }

        int deleted = noticeMapper.deleteNotice(id);
        if (deleted == 0) {
            throw new IllegalStateException("공지사항 삭제에 실패했습니다.");
        }
    }

    /**
     * Entity를 Response DTO로 변환
     */
    private NoticeResponse convertToResponse(Notice notice) {
        return NoticeResponse.builder()
                .id(notice.getId())
                .title(notice.getTitle())
                .content(notice.getContent())
                .author(notice.getAuthor())
                .viewCount(notice.getViewCount())
                .isFixed(notice.getIsFixed())
                .createdAt(notice.getCreatedAt())
                .updatedAt(notice.getUpdatedAt())
                .build();
    }
}
