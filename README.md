# Guestbook SSR 과제 정리

Spring Boot + Mustache 기반으로 `Guestbook` 방명록 기능을 서버 사이드 렌더링 방식으로 구현한 프로젝트입니다.

## 1. 요구사항

### Entity — Guestbook

- `id(Long, PK)`
- `author(String)`
- `content(String)`
- `createdAt(LocalDateTime)`

### 기능 구현

- `GET /guestbook`
  전체 목록 조회, 최신순 정렬
- `GET /guestbook/write`
  작성 폼 페이지
- `POST /guestbook/write`
  저장 후 목록 페이지로 redirect
- `POST /guestbook/{id}/delete`
  삭제 후 목록 페이지로 redirect

### Mustache 템플릿

- 목록 페이지
  `{{#list}}` 반복문 사용
- 작성 페이지
  `<form action="/guestbook/write" method="post">` 사용

## 2. 구현 내용

### Entity

`Guestbook` 엔티티는 아래 필드를 가집니다.

- `id`
- `author`
- `content`
- `createdAt`

`createdAt`은 `@CreationTimestamp`로 저장 시 자동 입력되도록 구성했습니다.

### 조회

- 방명록 목록은 전체 조회됩니다.
- 정렬은 `createdAt DESC`, 추가로 `id DESC` 기준으로 최신 글이 먼저 보이도록 구현했습니다.

### 작성

- `/guestbook/write`에서 작성 폼을 보여줍니다.
- 작성 완료 후 `redirect:/guestbook`으로 이동합니다.

### 삭제

- 목록 페이지에서 각 글마다 삭제 버튼을 제공합니다.
- 삭제 완료 후 `redirect:/guestbook`으로 이동합니다.

## 3. 파일 구성

### Java

- `src/main/java/com/example/spring_boot_ssr_test/guestbook/Guestbook.java`
  엔티티
- `src/main/java/com/example/spring_boot_ssr_test/guestbook/GuestbookRepository.java`
  최신순 조회 Repository
- `src/main/java/com/example/spring_boot_ssr_test/guestbook/GuestbookService.java`
  조회, 저장, 삭제 서비스
- `src/main/java/com/example/spring_boot_ssr_test/guestbook/GuestbookController.java`
  `/guestbook` 요청 처리

### Mustache

- `src/main/resources/templates/guestbook/list.mustache`
  목록 페이지
- `src/main/resources/templates/guestbook/write.mustache`
  작성 페이지

### 데이터

- `src/main/resources/db/data.sql`
  초기 테스트 데이터

## 4. 요구사항 매핑

| 요구사항 | 구현 여부 | 설명 |
| --- | --- | --- |
| `Guestbook` 엔티티 생성 | 완료 | `id`, `author`, `content`, `createdAt` 포함 |
| `GET /guestbook` | 완료 | 전체 목록 조회 및 최신순 정렬 |
| `GET /guestbook/write` | 완료 | 작성 폼 페이지 반환 |
| `POST /guestbook/write` | 완료 | 저장 후 목록으로 redirect |
| `POST /guestbook/{id}/delete` | 완료 | 삭제 후 목록으로 redirect |
| 목록 템플릿 `{{#list}}` 사용 | 완료 | `list.mustache`에서 반복 출력 |
| 작성 템플릿 form action 적용 | 완료 | `/guestbook/write` POST 사용 |

## 5. 실행 방법

```bash
./gradlew bootRun
```

Windows에서는 아래 명령으로 실행할 수 있습니다.

```powershell
.\gradlew.bat bootRun
```

실행 후 접속 주소:

- `http://localhost:8080/guestbook`

## 6. 테스트

아래 명령으로 테스트할 수 있습니다.

```powershell
.\gradlew.bat test
```

검증 내용:

- 목록 페이지 렌더링
- 작성 후 redirect 및 데이터 저장
- 삭제 후 redirect 및 데이터 삭제
