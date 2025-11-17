# SpringBoot 공지사항 API 서버

MyBatis와 MySQL을 사용한 SpringBoot 공지사항 API 서버입니다.

## 기술 스택

- **Java**: 17
- **Spring Boot**: 3.2.0
- **MyBatis**: 3.0.3
- **MySQL**: 8.0+
- **Lombok**: 최신 버전
- **Maven**: 빌드 도구

## 프로젝트 구조

```
SpringBoot-notice/
├── src/
│   ├── main/
│   │   ├── java/com/example/notice/
│   │   │   ├── NoticeApplication.java          # 메인 애플리케이션
│   │   │   ├── controller/
│   │   │   │   └── NoticeController.java       # REST API 컨트롤러
│   │   │   ├── service/
│   │   │   │   └── NoticeService.java          # 비즈니스 로직
│   │   │   ├── mapper/
│   │   │   │   └── NoticeMapper.java           # MyBatis 매퍼 인터페이스
│   │   │   ├── domain/
│   │   │   │   └── Notice.java                 # 엔티티
│   │   │   ├── dto/
│   │   │   │   ├── NoticeCreateRequest.java    # 생성 요청 DTO
│   │   │   │   ├── NoticeUpdateRequest.java    # 수정 요청 DTO
│   │   │   │   ├── NoticeResponse.java         # 응답 DTO
│   │   │   │   └── NoticeListResponse.java     # 목록 응답 DTO
│   │   │   └── exception/
│   │   │       ├── GlobalExceptionHandler.java # 전역 예외 처리
│   │   │       └── ErrorResponse.java          # 에러 응답 DTO
│   │   └── resources/
│   │       ├── mapper/
│   │       │   └── NoticeMapper.xml            # MyBatis XML 매퍼
│   │       ├── application.yml                 # 애플리케이션 설정
│   │       └── schema.sql                      # 데이터베이스 스키마
│   └── test/
└── pom.xml                                      # Maven 설정
```

## 데이터베이스 설정

### 1. MySQL 데이터베이스 생성

```bash
mysql -u root -p
```

```sql
CREATE DATABASE notice_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. 테이블 생성

`src/main/resources/schema.sql` 파일을 실행하여 테이블을 생성합니다.

```bash
mysql -u root -p notice_db < src/main/resources/schema.sql
```

### 3. application.yml 설정

`src/main/resources/application.yml` 파일에서 데이터베이스 접속 정보를 수정합니다.

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/notice_db?useSSL=false&serverTimezone=Asia/Seoul&characterEncoding=UTF-8
    username: root
    password: your_password  # 실제 비밀번호로 변경
```

## 실행 방법

### 1. Maven 빌드

```bash
mvn clean install
```

### 2. 애플리케이션 실행

```bash
mvn spring-boot:run
```

또는

```bash
java -jar target/notice-api-1.0.0.jar
```

서버는 `http://localhost:8080`에서 실행됩니다.

## API 엔드포인트

### 1. 공지사항 생성
```
POST /api/notices
Content-Type: application/json

{
  "title": "공지사항 제목",
  "content": "공지사항 내용",
  "author": "작성자",
  "isFixed": false
}
```

### 2. 공지사항 상세 조회
```
GET /api/notices/{id}
```

### 3. 공지사항 목록 조회 (페이징)
```
GET /api/notices?page=1&pageSize=10
```

### 4. 고정된 공지사항 목록 조회
```
GET /api/notices/fixed
```

### 5. 공지사항 수정
```
PUT /api/notices/{id}
Content-Type: application/json

{
  "title": "수정된 제목",
  "content": "수정된 내용",
  "isFixed": true
}
```

### 6. 공지사항 삭제
```
DELETE /api/notices/{id}
```

## API 테스트 예제 (cURL)

### 공지사항 생성
```bash
curl -X POST http://localhost:8080/api/notices \
  -H "Content-Type: application/json" \
  -d '{
    "title": "테스트 공지사항",
    "content": "테스트 내용입니다.",
    "author": "홍길동",
    "isFixed": false
  }'
```

### 공지사항 목록 조회
```bash
curl -X GET "http://localhost:8080/api/notices?page=1&pageSize=10"
```

### 공지사항 상세 조회
```bash
curl -X GET http://localhost:8080/api/notices/1
```

### 공지사항 수정
```bash
curl -X PUT http://localhost:8080/api/notices/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "수정된 제목",
    "content": "수정된 내용",
    "isFixed": true
  }'
```

### 공지사항 삭제
```bash
curl -X DELETE http://localhost:8080/api/notices/1
```

## 주요 기능

- ✅ 공지사항 CRUD (생성, 조회, 수정, 삭제)
- ✅ 페이징 처리
- ✅ 조회수 자동 증가
- ✅ 상단 고정 기능
- ✅ 유효성 검사
- ✅ 전역 예외 처리
- ✅ MyBatis를 통한 데이터베이스 접근

## 응답 예시

### 성공 응답
```json
{
  "id": 1,
  "title": "공지사항 제목",
  "content": "공지사항 내용",
  "author": "작성자",
  "viewCount": 0,
  "isFixed": false,
  "createdAt": "2025-11-17T10:00:00",
  "updatedAt": "2025-11-17T10:00:00"
}
```

### 목록 응답
```json
{
  "notices": [...],
  "currentPage": 1,
  "pageSize": 10,
  "totalCount": 50,
  "totalPages": 5
}
```

### 에러 응답
```json
{
  "timestamp": "2025-11-17T10:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "공지사항을 찾을 수 없습니다. ID: 999"
}
```

## 개발 환경

- IDE: IntelliJ IDEA / Eclipse / VS Code
- JDK: Java 17 이상
- Maven: 3.6 이상
- MySQL: 8.0 이상

## 라이센스

MIT License
