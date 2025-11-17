-- =============================================
-- 공지사항 데이터베이스 스키마
-- =============================================

-- 데이터베이스 생성
CREATE DATABASE IF NOT EXISTS notice_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE notice_db;

-- 공지사항 테이블 생성
CREATE TABLE IF NOT EXISTS notices (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '공지사항 ID',
    title VARCHAR(200) NOT NULL COMMENT '제목',
    content TEXT NOT NULL COMMENT '내용',
    author VARCHAR(50) NOT NULL COMMENT '작성자',
    view_count INT DEFAULT 0 COMMENT '조회수',
    is_fixed BOOLEAN DEFAULT FALSE COMMENT '상단 고정 여부',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '생성일시',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '수정일시',
    
    INDEX idx_created_at (created_at DESC),
    INDEX idx_is_fixed (is_fixed)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='공지사항';

-- 샘플 데이터 삽입
INSERT INTO notices (title, content, author, is_fixed) VALUES
('시스템 점검 안내', '2025년 11월 20일 오전 2시부터 4시까지 시스템 정기 점검이 예정되어 있습니다. 해당 시간에는 서비스 이용이 제한될 수 있습니다.', '관리자', TRUE),
('신규 기능 업데이트', '사용자 편의성을 개선한 신규 기능이 추가되었습니다. 자세한 내용은 공지사항을 확인해주세요.', '관리자', TRUE),
('개인정보 처리방침 변경 안내', '개인정보 처리방침이 일부 변경되었습니다. 2025년 12월 1일부터 적용됩니다.', '관리자', FALSE),
('서비스 이용 가이드', '서비스를 처음 이용하시는 분들을 위한 상세 가이드가 준비되어 있습니다.', '운영팀', FALSE),
('고객센터 운영시간 안내', '고객센터 운영시간은 평일 오전 9시부터 오후 6시까지입니다.', '고객지원팀', FALSE);
