# Todo List (Spring Boot + React)

세션 기반 회원 인증과 사용자별 Todo CRUD를 제공하는 풀스택 예제 프로젝트입니다.

## 기술 스택

**Backend**
- Java 21, Spring Boot 3.x
- Spring Web (REST API), Spring Data JPA, Spring Security (BCrypt)
- H2 Database (파일 모드)

**Frontend**
- React 19 + Vite
- React Router, Axios

## 프로젝트 구조

```
claude_todolist/
├── src/main/java/com/example/demo/   # 백엔드 (Spring Boot)
│   ├── controller/                   # REST 컨트롤러
│   ├── service/                      # 비즈니스 로직
│   ├── repository/                   # JPA 레포지토리
│   ├── entity/                       # JPA 엔티티
│   ├── dto/                          # 요청/응답 DTO
│   ├── config/                       # Security / CORS 설정
│   └── exception/                    # 전역 예외 처리
├── src/main/resources/
│   └── application.properties
├── frontend/                         # 프론트엔드 (React + Vite)
│   └── src/
│       ├── api.js                    # axios API 클라이언트
│       ├── App.jsx                   # 라우팅 + 인증 상태
│       └── pages/                    # 로그인/회원가입/투두 페이지
└── data/                             # H2 DB 파일 (git 제외)
```

## 실행 방법

백엔드와 프론트엔드를 각각 실행합니다.

### 1. 백엔드 (포트 8080)

```bash
./gradlew bootRun
```

### 2. 프론트엔드 (포트 5173)

```bash
cd frontend
npm install
npm run dev
```

브라우저에서 **http://localhost:5173** 으로 접속합니다.

## 주요 API

| Method | URL | 설명 |
|--------|-----|------|
| POST | `/api/signup` | 회원가입 |
| POST | `/api/login` | 로그인 (세션 생성) |
| POST | `/api/logout` | 로그아웃 |
| GET | `/api/me` | 현재 로그인 유저 조회 |
| GET | `/api/todos` | 내 Todo 전체 조회 |
| POST | `/api/todos` | Todo 등록 |
| PATCH | `/api/todos/{id}/toggle` | 완료 상태 토글 |
| DELETE | `/api/todos/{id}` | Todo 삭제 |

## 보안

- 비밀번호는 BCrypt로 단방향 해시되어 저장됩니다.
- 인증은 세션(쿠키) 기반이며, 로그인한 사용자는 본인의 Todo만 접근할 수 있습니다.
