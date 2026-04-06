# Spring Boot 문서·스펙 주도 에이전트 개발 운영 가이드라인 v1 

## 0. 이 문서는 무엇을 위한 문서인가

이 문서는 자전거 라이딩 커뮤니티 앱 백엔드 프로젝트를 Spring Boot 기반 모듈형 모놀리식으로 개발할 때, AI 에이전트를 일관된 방식으로 활용하기 위한 팀 운영 기준이다.

이 문서의 목표는 아래 4가지다.

- 요구사항과 설계를 코드보다 먼저 명확히 한다.
- 기능을 작은 작업카드 단위로 쪼개고 빠르게 검증한다.
- 코드, 테스트, 문서, API 계약을 항상 같은 상태로 맞춘다.
- AI가 읽기 쉬운 구조와 사람이 유지보수하기 쉬운 구조를 함께 만든다.

## 1. 프로젝트 기본 전제

### 1.1 프로젝트 범위

현재 MVP 기준 주요 모듈은 아래와 같다.

- auth
- user
- ride
- post
- friend
- ranking
- common

### 1.2 기술 스택

- **Backend**: Spring Boot
- **API 스타일**: REST 중심
- **데이터베이스**: PostgreSQL + PostGIS 예정
- **인증**: OAuth2 기반 소셜 로그인 + JWT
- **캐시/비동기**: Redis, Queue 추후 도입 가능
- **문서화**: OpenAPI + 필요 시 REST Docs
- **테스트**: Unit / Integration / API 중심

### 1.3 아키텍처 방향

- 구조는 모듈형 모놀리식
- 전역 controller/service/repository/entity 구조 금지
- 각 기능은 도메인 모듈 내부 응집도를 우선한다
- 모듈 내부 기본 구조는 아래를 따른다

```text
{module}/
  api/
  application/
  domain/
  infrastructure/
```

## 2. 핵심 원칙

### 원칙 1. 코딩보다 먼저 문서와 스펙을 확정한다

작업 시작 전에 최소한 아래 5개는 있어야 한다.

- 문제 정의
- 범위 / 비범위
- 완료 기준
- 제약 조건
- 검증 방법

문서가 비어 있거나 모호하면 에이전트 산출물도 흔들린다.

### 원칙 2. 한 요청은 하나의 검증 가능한 작업카드만 다룬다

“인증 시스템 다 만들어줘” 같은 요청은 금지한다.
반드시 아래처럼 자른다.

- 친구 요청 API 추가
- 댓글 삭제 정책 반영
- 라이딩 종료 시 통계 집계 테스트 추가
- 지역 랭킹 조회 응답 DTO 분리

큰 요청은 구현은 많이 나와도 검증이 어렵고 재작업 비용이 커진다.

### 원칙 3. 완료는 코드가 아니라 검증까지 포함한다

작업 완료는 아래 3개가 모두 충족될 때만 인정한다.

- 기능이 의도대로 동작한다.
- 검증 명령어가 통과한다.
- 관련 문서가 최신 상태다.

### 원칙 4. 문서와 코드는 같은 턴에 맞춘다

구현하고 나중에 문서를 고치는 방식은 금지한다.
구현이 끝난 턴에 아래도 같이 갱신한다.

- 스프린트 상태
- 작업카드 체크박스
- 모듈 문서
- API 문서
- 필요 시 ADR
- 테스트 인벤토리

### 원칙 5. AI는 코드 생성기가 아니라 검증 가능한 실행 단위다

에이전트에게는 “알아서 구현”이 아니라 아래를 준다.

- 관련 문서
- 요구사항
- 제약사항
- 결과물 형식
- 검증 명령어
- 보고 형식

즉, 자유 지시문이 아니라 작업 지시서를 준다.

## 3. 저장소 기본 구조

```text
backend/
├─ docs/
│  ├─ README.md
│  ├─ 00-product/
│  │  ├─ vision.md
│  │  ├─ glossary.md
│  │  └─ scope-mvp.md
│  ├─ 01-architecture/
│  │  ├─ system-overview.md
│  │  ├─ package-rules.md
│  │  ├─ event-flow.md
│  │  └─ decisions/
│  │     └─ ADR-001-domain-module-structure.md
│  ├─ 02-modules/
│  │  ├─ auth.md
│  │  ├─ user.md
│  │  ├─ ride.md
│  │  ├─ post.md
│  │  ├─ friend.md
│  │  └─ ranking.md
│  ├─ 03-api/
│  │  ├─ api-overview.md
│  │  └─ error-codes.md
│  ├─ 04-testing/
│  │  ├─ strategy.md
│  │  └─ inventory.md
│  └─ sprints/
│     ├─ sprint-001.md
│     └─ sprint-template.md
├─ specs/
│  ├─ openapi/
│  │  ├─ openapi.yaml
│  │  ├─ paths/
│  │  └─ schemas/
│  └─ events/
│     ├─ ride-finished.md
│     └─ friend-requested.md
├─ agents/
│  ├─ architect.md
│  ├─ backend-domain-agent.md
│  ├─ qa-agent.md
│  └─ document-owner.md
├─ src/
│  ├─ main/java/com/yourcompany/riding/
│  │  ├─ RidingApplication.java
│  │  ├─ common/
│  │  ├─ auth/
│  │  ├─ user/
│  │  ├─ ride/
│  │  ├─ post/
│  │  ├─ friend/
│  │  └─ ranking/
│  ├─ main/resources/
│  └─ test/java/com/yourcompany/riding/
└─ build.gradle.kts
```

### 구조 원칙

- `docs/`: 사람이 읽는 설명과 의사결정
- `specs/`: 기계가 읽는 계약과 이벤트 정의
- `agents/`: 역할, 책임, 수정 범위, 보고 형식
- `src/`: 실제 구현
- `docs`와 `specs`는 코드보다 먼저 갱신 대상

## 4. 패키지 규칙

### 4.1 금지 구조

아래처럼 전역 레이어형 구조는 금지한다.

```text
controller/
service/
repository/
entity/
dto/
```

### 4.2 허용 구조

각 모듈은 아래 구조를 따른다.

```text
ride/
  api/
  application/
  domain/
  infrastructure/
```

### 4.3 각 레이어 책임

#### api
- Controller
- Request DTO
- Response DTO
- Swagger/OpenAPI annotation
- 입력값 검증

#### application
- 유스케이스
- 트랜잭션 경계
- command / result / query
- 이벤트 발행
- 여러 도메인 객체 조합

#### domain
- 핵심 규칙
- 엔티티 / 값 객체 / enum
- 정책 객체
- repository port
- 상태 변화 규칙

#### infrastructure
- JPA 구현체
- 외부 API 연동
- Redis/S3/OAuth client
- DB adapter
- 메시징 / queue / outbox

### 4.4 패키지 규칙

- 모듈 밖 클래스 직접 참조 최소화
- 가능하면 이벤트 기반 연동 우선
- DTO와 Entity 혼용 금지
- `domain` 레이어에 Spring Web 의존성 금지
- 공통화는 마지막에만 한다
- “일단 common으로 빼기” 금지

## 5. 문서 구조 규칙

### 5.1 문서 분류

문서는 아래 4가지로 나눈다.

#### 제품 문서
- 서비스 목표
- MVP 범위
- 용어 정의
- 비범위

#### 아키텍처 문서
- 시스템 개요
- 패키지 구조
- 모듈 경계
- 이벤트 흐름
- 기술 선택 근거

#### 모듈 문서
각 모듈마다 1문서 이상 유지한다.
예:
- `docs/02-modules/ride.md`
- `docs/02-modules/post.md`

#### API / 테스트 문서
- API 계약
- 에러 코드
- 테스트 전략
- 테스트 인벤토리

### 5.2 문서 상태

모든 문서는 아래 상태 중 하나를 가진다.

- `draft`
- `review`
- `approved`
- `archived`

### 5.3 문서 분리 기준

아래 중 하나면 문서를 분리한다.

- 500줄 초과
- 섹션 10개 초과
- 여러 모듈이 섞임
- API/테스트/운영 규칙이 한 문서에 혼합됨

## 6. 작업카드 운영 규칙

### 6.1 기본 원칙

- 1요청 = 1작업카드
- 한 카드 안에는 하나의 검증 가능한 결과물만 둔다
- 결과 파일, 영향 범위, 검증 방법이 예상 가능해야 한다
- 실패 시 복구 방법 또는 롤백 기준이 있어야 한다

### 6.2 작업카드 템플릿

```markdown
### Task: 친구 요청 보내기 API 추가

| 항목 | 내용 |
|------|------|
| ID | S1-BE-003 |
| 우선순위 | P1 |
| 담당 Agent | Backend Domain Agent |
| 모듈 | friend |
| 상태 | 대기 / 진행중 / 완료 |

#### 작업 설명
로그인 사용자가 다른 사용자에게 친구 요청을 보낼 수 있다.

#### 스펙
- 입력: targetUserId
- 출력: requestId, status
- 상태 변화: NONE -> REQUESTED
- 예외:
    - 자기 자신에게 요청 불가
    - 이미 친구면 요청 불가
    - 대기 중 요청이 있으면 중복 요청 불가

#### 완료 조건 (DoD)
- [ ] API 구현
- [ ] 서비스/도메인 테스트 추가
- [ ] OpenAPI 초안 갱신
- [ ] friend 모듈 문서 갱신
- [ ] 스프린트 문서 체크박스 갱신

#### 검증 명령어
- `./gradlew test --tests "*Friend*"`
- `./gradlew build`
```

## 7. 스프린트 운영 방식

### 7.1 권장 스프린트 단위

- **기간**: 반나절 ~ 1일
- **작업 수**: 3 ~ 7개
- **우선순위**: P0 / P1 / P2

### 7.2 스프린트 시작 체크리스트

- [ ] 이번 스프린트 목표를 한 문장으로 적었다.
- [ ] 비범위를 명시했다.
- [ ] 작업카드별 완료 기준을 적었다.
- [ ] 에이전트별 담당과 수정 범위를 정했다.
- [ ] 블로커(키, 계정, 외부 연동, DB 마이그레이션)를 확인했다.

### 7.3 스프린트 종료 체크리스트

- [ ] 기능 동작을 확인했다.
- [ ] 회귀 위험을 점검했다.
- [ ] 테스트를 통과했다.
- [ ] 문서를 갱신했다.
- [ ] 후속 작업을 다음 스프린트 입력으로 정리했다.
- [ ] 필요 시 ADR를 남겼다.

## 8. 역할 정의

역할은 많아도 되지만, 수정 가능 영역과 금지 영역이 반드시 있어야 한다. 역할 문서에는 역할 이름, 책임 범위, 수정 가능 영역, 수정 금지 영역, 입력 문서, 결과 보고 형식을 적어야 한다.

### 8.1 PM / Task Owner
- **책임**
  - 스프린트 목표 정의
  - 작업카드 분해
  - 비범위 관리
  - 완료 기준 확인
- **수정 가능**
  - `docs/sprints/*`
  - 범위 문서
- **수정 금지**
  - 구현 코드 직접 대량 수정 금지

### 8.2 Architect Agent
- **책임**
  - 패키지 구조
  - 모듈 경계
  - 공통 규칙
  - 기술 선택
  - ADR 판단
- **수정 가능**
  - `docs/01-architecture/*`
  - `agents/*`
  - 공통 패키지 규칙
- **수정 금지**
  - 기능 구현 세부 수정 주도 금지

### 8.3 Backend Domain Agent
- **책임**
  - 기능 구현
  - 모듈 내부 설계
  - 테스트 추가
  - DTO / API / 도메인 규칙 구현
- **수정 가능**
  - 담당 모듈 하위 파일
  - 해당 모듈 문서
  - 관련 OpenAPI 스펙
- **수정 금지**
  - 다른 모듈 대규모 수정
  - 공통 구조 임의 변경

### 8.4 QA / Test Agent
- **책임**
  - 테스트 시나리오 정리
  - 회귀 케이스 정의
  - 품질 게이트 확인
  - 경계값/권한/동시성 검토
- **수정 가능**
  - `src/test/**`
  - `docs/04-testing/*`

### 8.5 Document Owner
- **책임**
  - 문서 누락 확인
  - 작업 종료 시 문서 동기화 확인
  - 문서 상태 관리
  - 오래된 문서 아카이빙
- **수정 가능**
  - `docs/**`
  - `specs/**`

## 9. 실행 루프

### Step 1. 작업카드 생성
PM 또는 작업 소유자가 카드 작성

### Step 2. 선행 문서 확인
에이전트는 작업 전 아래를 확인한다.
- 관련 모듈 문서
- OpenAPI/이벤트 스펙
- 기존 테스트
- ADR
- 현재 스프린트 상태

### Step 3. 작업 단위 요청
좋은 요청 예시:
```text
S1-BE-003 작업만 처리해줘.
- friend 모듈 내에서만 구현
- 친구 요청 생성 API 추가
- 중복 요청 방지 포함
- 변경 파일, 테스트 결과, 남은 리스크를 함께 보고해줘
```

### Step 4. 구현 직후 검증
최소 검증:
- compile/build
- 단위 테스트
- 통합/API 테스트
- 실패 케이스
- 로그/예외 추적 가능 여부

### Step 5. 같은 턴 문서 동기화
구현이 끝났으면 같은 턴에:
- 작업카드 상태 갱신
- 모듈 문서 반영
- API 스펙 반영
- 테스트 inventory 반영
- 필요 시 ADR 작성

## 10. 프롬프트 작성 표준

에이전트 프롬프트는 자유 요청이 아니라 재현 가능한 작업 지시서여야 한다. 필수 섹션은 컨텍스트, 요구사항, 기술 명세, 제약사항, 예상 결과물, 검증 방법, 결과 보고 형식이다.

```markdown
# 10.1 공통 프롬프트 템플릿

## 컨텍스트
- 현재 상태:
- 관련 문서:
- 관련 모듈:
- 현재 스프린트:

## 요구사항
1.
2.
3.

## 기술 명세
- Spring Boot MVC
- 모듈형 구조
- JPA 기반
- DTO / Entity 분리
- domain 규칙은 domain 또는 policy 객체에 위치

## 제약 조건
- 해당 모듈 내부에서만 작업
- 공통 구조 임의 변경 금지
- 영향 범위 최소화
- 문서 미갱신 금지

## 예상 결과물
- [ ] src/main/...
- [ ] src/test/...
- [ ] docs/02-modules/...
- [ ] specs/openapi/...

## 검증 방법
- `./gradlew test --tests "*대상*"`
- `./gradlew build`

## 결과 보고 형식
- 변경 파일
- 핵심 변경 요약
- 테스트 결과
- 남은 리스크
- 미확정 사항
```

## 11. 품질 게이트

원본 가이드의 “테스트 실패 상태 완료 금지”, “문서 불일치 머지 금지” 원칙은 그대로 유지한다.

### 11.1 필수 검증 순서
```bash
./gradlew clean test
./gradlew build
./gradlew bootRun
```
문서 도구를 붙였다면 추가:
```bash
./gradlew asciidoctor
./gradlew openApiGenerate
```

### 11.2 최소 기준
- 단위 테스트 통과
- 통합/API 테스트 통과
- 빌드 성공
- 서버 기동 확인
- 문서 갱신 확인
- 신규 API가 있으면 OpenAPI 반영
- 설계 변경이 있으면 ADR 여부 검토

### 11.3 완료 금지 조건
- 테스트 실패 상태
- 문서 미갱신 상태
- OpenAPI 계약과 구현 불일치
- 로컬 기동 미확인 상태
- “나중에 문서화” 상태

## 12. 테스트 전략

원본 가이드의 테스트 전략은 그대로 유효하다. 핵심 로직 단위 테스트, 주요 흐름 검증, 권한/검증/경계값, 동시성, 회귀 테스트를 포함해야 한다.

### 12.1 권장 비율
- **Unit**: 60 ~ 70%
- **Integration/API**: 30 ~ 40%
- **성능/동시성**: 위험 구간 중심

### 12.2 최소 테스트 세트
- domain policy 단위 테스트
- application service 테스트
- controller/API 테스트
- 권한/검증 실패 테스트
- 회귀 버그 재현 테스트

### 12.3 테스트 인벤토리 규칙

신규 테스트 추가 시 `docs/04-testing/inventory.md`에 최소 아래를 남긴다.

- 모듈:
- 기능:
- 테스트 클래스:
- 정상/실패/경계값 포함 여부:
- 회귀 버그 커버 여부:

## 13. ADR 운영 기준

기술 스택 변경, 아키텍처 구조 변경, 보안/성능 정책 변경, 외부 연동 방식 변경, 운영 규칙 변경 시 ADR를 남긴다.

### 13.1 ADR 템플릿

```markdown
# ADR-XXX: {제목}

## 상태
draft / approved

## 배경

## 결정

## 대안

## 영향

## 관련 스프린트 / 문서
```

### 13.2 이 프로젝트에서 ADR가 필요한 예시
- Spring MVC 유지 / WebFlux 보류
- PostgreSQL + PostGIS 채택
- 도메인 모듈형 구조 채택
- 이벤트 기반 모듈 연동 채택
- OpenAPI를 계약 원천으로 사용

## 14. 모듈 문서 템플릿

예: `docs/02-modules/ride.md`

```markdown
# ride module

## 목적
라이딩 시작, 진행, 종료, GPS 경로 저장을 담당한다.

## 책임 범위
- 라이딩 세션 생성
- 트랙 포인트 저장
- 라이딩 요약 계산
- 공식 자전거길 판정 입력 생성

## 제공 기능
- 라이딩 시작
- 라이딩 종료
- 라이딩 상세 조회

## 외부 의존성
- Map matching
- 위치 데이터 저장
- 프로필 통계 갱신 이벤트

## 핵심 정책
- 최소 저장 거리
- GPS 이상치 제거
- 헬멧 인증 처리 방식

## 상태값
- READY
- RIDING
- PAUSED
- FINISHED
- FAILED

## 발행 이벤트
- RideFinishedEvent

## 수신 이벤트
- 없음

## 미확정 사항
- 헬멧 인증 필수 여부
- 백그라운드 추적 정책
```

## 15. 실패 패턴과 방지 규칙

### 패턴 1. 같은 파일을 여러 에이전트가 동시에 수정
- **방지**: 스프린트 단위 파일 소유권 지정, 작업카드에 “주 수정 파일” 적기

### 패턴 2. 너무 큰 요청을 한 번에 던짐
- **방지**: 1요청 1작업카드, 최대 한 모듈, 한 기능, 한 결과물 기준으로 분해

### 패턴 3. 코드만 바꾸고 문서 누락
- **방지**: DoD에 문서 항목 강제, 완료 보고 형식에 문서 갱신 포함

### 패턴 4. QA가 마지막에만 등장
- **방지**: 작업 중간에 테스트 케이스 점검, 위험 기능은 구현 전 테스트 포인트부터 작성

## 16. 팀 공통 선언

우리는 AI 에이전트를 사용하지만,
- 결정은 문서로 남기고,
- 구현은 스펙으로 검증하며,
- 완료는 코드·테스트·문서가 함께 충족될 때만 인정한다.

**한 줄 운영 원칙**:  
생각은 문서로, 실행은 작업카드로, 완료는 검증으로 증명한다.

## 17. 바로 실행할 다음 작업

이제 바로 이어서 만들면 좋은 파일 4개는 이거야.

### 1) AGENTS.md
- Architect
- Backend Domain Agent
- QA/Test Agent
- Document Owner
- 각 역할 수정 가능 범위

### 2) docs/01-architecture/package-rules.md
- 모듈형 구조 규칙
- 금지 구조
- 레이어 책임
- 모듈 간 참조 규칙

### 3) docs/sprints/sprint-template.md
- 스프린트 목표
- 비범위
- 작업카드
- DoD
- 검증 명령어
- 회고

### 4) docs/02-modules/ride.md
- 제일 먼저 구체화할 모듈 문서

