package com.example.notice.mapper;

import com.example.notice.domain.Notice;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 공지사항 MyBatis Mapper 인터페이스
 */
@Mapper
public interface NoticeMapper {
    
    /**
     * 공지사항 생성
     */
    void insertNotice(Notice notice);
    
    /**
     * 공지사항 ID로 조회
     */
    Notice selectNoticeById(Long id);
    
    /**
     * 공지사항 목록 조회 (페이징)
     */
    List<Notice> selectNoticeList(
        @Param("offset") int offset, 
        @Param("pageSize") int pageSize
    );
    
    /**
     * 전체 공지사항 개수 조회
     */
    long countNotices();
    
    /**
     * 공지사항 수정
     */
    int updateNotice(Notice notice);
    
    /**
     * 공지사항 삭제
     */
    int deleteNotice(Long id);
    
    /**
     * 조회수 증가
     */
    void incrementViewCount(Long id);
    
    /**
     * 고정된 공지사항 목록 조회
     */
    List<Notice> selectFixedNotices();
}
