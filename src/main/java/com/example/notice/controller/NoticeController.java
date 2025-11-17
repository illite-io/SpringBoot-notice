package com.example.notice.controller;

import com.example.notice.dto.*;
import com.example.notice.service.NoticeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 공지사항 REST API Controller
 */
@RestController
@RequestMapping("/api/notices")
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeService noticeService;

    /**
     * 공지사항 생성
     * POST /api/notices
     */
    @PostMapping
    public ResponseEntity<NoticeResponse> createNotice(
            @Valid @RequestBody NoticeCreateRequest request) {
        NoticeResponse response = noticeService.createNotice(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * 공지사항 상세 조회
     * GET /api/notices/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<NoticeResponse> getNotice(@PathVariable Long id) {
        NoticeResponse response = noticeService.getNotice(id);
        return ResponseEntity.ok(response);
    }

    /**
     * 공지사항 목록 조회 (페이징)
     * GET /api/notices?page=1&pageSize=10
     */
    @GetMapping
    public ResponseEntity<NoticeListResponse> getNoticeList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        NoticeListResponse response = noticeService.getNoticeList(page, pageSize);
        return ResponseEntity.ok(response);
    }

    /**
     * 고정된 공지사항 목록 조회
     * GET /api/notices/fixed
     */
    @GetMapping("/fixed")
    public ResponseEntity<List<NoticeResponse>> getFixedNotices() {
        List<NoticeResponse> response = noticeService.getFixedNotices();
        return ResponseEntity.ok(response);
    }

    /**
     * 공지사항 수정
     * PUT /api/notices/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<NoticeResponse> updateNotice(
            @PathVariable Long id,
            @Valid @RequestBody NoticeUpdateRequest request) {
        NoticeResponse response = noticeService.updateNotice(id, request);
        return ResponseEntity.ok(response);
    }

    /**
     * 공지사항 삭제
     * DELETE /api/notices/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNotice(@PathVariable Long id) {
        noticeService.deleteNotice(id);
        return ResponseEntity.noContent().build();
    }
}
