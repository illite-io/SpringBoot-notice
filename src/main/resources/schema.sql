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
-- +------------+--------------+------+-----+-------------------+-----------------------------------------------+
-- | Field      | Type         | Null | Key | Default           | Extra                                         |
-- +------------+--------------+------+-----+-------------------+-----------------------------------------------+
-- | id         | bigint       | NO   | PRI | NULL              | auto_increment                                |
-- | title      | varchar(200) | NO   |     | NULL              |                                               |
-- | content    | text         | NO   |     | NULL              |                                               |
-- | author     | varchar(50)  | NO   |     | NULL              |                                               |
-- | view_count | int          | YES  |     | 0                 |                                               |
-- | is_fixed   | tinyint(1)   | YES  | MUL | 0                 |                                               |
-- | created_at | datetime     | NO   | MUL | CURRENT_TIMESTAMP | DEFAULT_GENERATED                             |
-- | updated_at | datetime     | NO   |     | CURRENT_TIMESTAMP | DEFAULT_GENERATED on update CURRENT_TIMESTAMP |
-- +------------+--------------+------+-----+-------------------+-----------------------------------------------+