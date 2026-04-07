# cling-was

Spring Boot 기반 자전거 라이딩 커뮤니티 백엔드 프로젝트입니다.
이 저장소는 **문서·스펙 주도 개발(SDD/CDD)** 과 **에이전트 협업 방식**을 기본 운영 원칙으로 사용합니다.

## 1) 프로젝트 소개

- 목표: 라이딩 기록, 커뮤니티, 친구, 랭킹 기능을 MVP로 구현
- 아키텍처: 모듈형 모놀리식 (도메인 모듈 중심)
- 핵심 원칙:
  - 코드보다 문서/스펙 선행
  - 1요청 = 1작업카드
  - 완료 기준은 코드 + 테스트 + 문서 동기화

주요 모듈:
- `auth`, `user`, `ride`, `post`, `friend`, `ranking`, `common`

## 2) 기술 스택

- Language: Kotlin (JVM 21)
- Framework: Spring Boot (WebMVC, Validation, Security, JPA)
- DB: PostgreSQL (+ PostGIS 예정)
- Schema Migration: Flyway
- Contract: OpenAPI
- Test: JUnit5, Spring Boot Test

## 3) 저장소 구조

```text
cling-was/
├─ AGENTS.md                    # 에이전트 역할/수정 범위 요약
├─ agent-coding-guideline.md    # 팀 운영 상세 가이드(핵심 기준서)
├─ agents/                       # 역할별 상세 정의
├─ docs/
│  ├─ README.md
│  ├─ 00-product/
│  ├─ 01-architecture/
│  │  ├─ package-rules.md
│  │  └─ decisions/             # ADR 저장 위치
│  ├─ 02-modules/
│  ├─ 03-api/
│  ├─ 04-testing/
│  ├─ prompt/
│  └─ sprints/
├─ specs/
│  ├─ openapi/
│  │  ├─ openapi.yaml
│  │  ├─ paths/
│  │  └─ schemas/
│  └─ events/
└─ src/
   ├─ main/kotlin/com/cling/was/
   │  ├─ {module}/api
   │  ├─ {module}/application
   │  ├─ {module}/domain
   │  └─ {module}/infrastructure
   └─ test/
```

모듈 내부 기본 구조:

```text
{module}/
  api/
  application/
  domain/
  infrastructure/
```

## 4) 개발자가 에이전트를 사용하는 방법

### 4.1 작업 시작 전에 할 일

1. 작업카드를 먼저 1개로 자릅니다. (기능 하나만)
2. 아래 문서를 먼저 읽고 컨텍스트로 제공합니다.
3. 완료 기준(DoD)과 검증 명령어를 프롬프트에 명시합니다.

### 4.2 항상 같이 주면 좋은 컨텍스트 파일

공통(필수):
- `AGENTS.md`
- `agent-coding-guideline.md`
- `docs/01-architecture/package-rules.md`
- `docs/sprints/sprint-template.md`

기능 구현 시:
- `docs/02-modules/{module}.md`
- `specs/openapi/openapi.yaml`
- 관련 테스트 파일(`src/test/**`)

테스트 강화 시:
- `docs/04-testing/strategy.md`
- `docs/04-testing/inventory.md`

문서/스펙 동기화 시:
- `docs/03-api/api-overview.md`
- `docs/03-api/error-codes.md`
- `specs/openapi/**`

### 4.3 프롬프트 작성 방식 (권장 템플릿)

아래 형식으로 요청하면 결과 품질이 가장 안정적입니다.

```markdown
## 컨텍스트
- 현재 상태:
- 관련 문서:
- 대상 모듈:
- 현재 스프린트/작업카드 ID:

## 요구사항
1)
2)

## 제약 조건
- 모듈 경계 준수
- 공통 구조 임의 변경 금지
- DTO/Entity 혼용 금지
- 문서 동기화 필수

## 예상 결과물
- src/main/...
- src/test/...
- docs/...
- specs/openapi/...

## 검증 방법
- ./gradlew test --tests "*대상*"
- ./gradlew build

## 결과 보고 형식
- 변경 파일
- 핵심 변경
- 테스트 결과
- 남은 리스크
```

## 5) ADR 참조/작성 방법

ADR는 `docs/01-architecture/decisions/` 아래에 둡니다.

### 5.1 언제 ADR가 필요한가

- 기술 스택 변경
- 아키텍처/모듈 경계 변경
- 보안/성능 정책 변경
- 외부 연동 방식의 구조적 변경

### 5.2 프롬프트에서 ADR를 참조하는 법

프롬프트에 아래처럼 명시합니다.

```markdown
- ADR 참조: `docs/01-architecture/decisions/ADR-00X-xxxx.md`
- 이번 변경이 ADR 대상인지 판단하고, 필요 시 ADR draft까지 생성
```

### 5.3 ADR 최소 템플릿

```markdown
# ADR-XXX: {제목}

## 상태
- draft | approved

## 배경
## 결정
## 대안
## 영향
## 관련 문서/스프린트
```

## 6) 권장 개발 루프

1. 작업카드 작성/확정
2. 관련 문서/스펙 확인
3. 에이전트에 단일 작업 요청
4. 구현 + 테스트 실행
5. 같은 턴에 문서/스펙 동기화
6. 리스크/미확정 사항 보고

## 7) IDE 온보딩: dev 서버 실행(IntelliJ / VSCode)

### 7.1 공통 준비

- JDK 21 설치 및 프로젝트 JDK/Gradle JVM을 21로 설정
- 루트 `.env.dev`에 로컬 개발 DB 정보 설정
- 로컬 PostgreSQL 컨테이너 실행

```bash
docker compose --env-file .env.dev -f docker-compose.dev.yml up -d
```

### 7.2 IntelliJ에서 dev 서버 실행

1. `src/main/kotlin/com/cling/was/ClingWasApplication.kt`를 연다.
2. `main` 함수 왼쪽 실행 아이콘을 누른다.
3. Run Configuration의 Environment variables에 `SPRING_PROFILES_ACTIVE=dev` 추가
4. 실행 후 로그에서 기동 여부를 확인한다.

### 7.3 VSCode에서 dev 서버 실행

VSCode 터미널에서 아래 명령으로 실행한다.

```bash
SPRING_PROFILES_ACTIVE=dev ./gradlew bootRun
```

필요하면 `launch.json`의 env에도 `SPRING_PROFILES_ACTIVE=dev`를 동일하게 추가한다.

### 7.4 IDE 공통 테스트 실행

- 전체 테스트: `src/test/kotlin/com/cling/was/ClingWasApplicationTests.kt` 또는 Gradle test task
- 특정 테스트: `CommonTestControllerTest` 우클릭 실행(또는 클래스 단위 실행)
- 권장 순서: 단일 테스트 -> 전체 테스트 -> `build`

### 7.5 터미널에서 같이 쓰는 명령어

```bash
./gradlew test
./gradlew build
./gradlew test --tests "*CommonTestControllerTest"
SPRING_PROFILES_ACTIVE=dev ./gradlew bootRun
```

### 7.6 자주 보는 포인트

- `ClingWasApplicationTests` 는 현재 JPA/DataSource가 필요한 전체 컨텍스트 테스트이므로, DB 설정이 없으면 실패할 수 있습니다.
- `common` 같은 컨트롤러 슬라이스 테스트는 더 빨리 검증할 수 있습니다.
- 개발 초기에 서버 실행이 막히면, 먼저 테스트 슬라이스부터 확인하는 것이 좋습니다.

## 8) 빠른 검증 명령어

```bash
./gradlew test
./gradlew build
```

특정 테스트만 빠르게 확인:

```bash
./gradlew test --tests "*CommonTestControllerTest"
```

## 9) Docker Compose 기반 환경 세팅

### 9.1 관련 파일

- `docker-compose.dev.yml`: 로컬 개발용 PostgreSQL 전용
- `docker-compose.prod.yml`: 배포용(app + PostgreSQL)
- `Dockerfile`: 앱 컨테이너 빌드/실행
- `.env.dev`: 로컬 개발 환경 변수
- `.env.prod`: 배포 환경 변수
- `src/main/resources/application-dev.yaml`: dev 프로필 DB 설정
- `src/main/resources/application-prod.yaml`: prod 프로필 DB 설정

### 9.2 로컬 개발 환경(dev)

1. `.env.dev` 파일을 루트에 두고 값 확인:

```dotenv
POSTGRES_DB=cling_db_dev
POSTGRES_USER=cling
POSTGRES_PASSWORD=cling
DB_PORT=5432
TZ=Asia/Seoul
```

2. PostgreSQL 컨테이너 실행:

```bash
docker compose --env-file .env.dev -f docker-compose.dev.yml up -d
```

3. 앱 실행 시 `dev` 프로필 활성화:
- IntelliJ: Run Configuration > Environment variables > `SPRING_PROFILES_ACTIVE=dev`
- VSCode/터미널: `SPRING_PROFILES_ACTIVE=dev ./gradlew bootRun`

4. 로컬 DB 종료:

```bash
docker compose --env-file .env.dev -f docker-compose.dev.yml down
```

### 9.3 배포 환경(prod, 단일 서버 Compose)

1. `.env.prod` 파일 값 점검(특히 비밀번호):

```dotenv
POSTGRES_DB=cling_prod
POSTGRES_USER=cling
POSTGRES_PASSWORD=change-me
APP_PORT=8080
TZ=Asia/Seoul
```

2. 앱+DB 빌드 및 실행:

```bash
docker compose --env-file .env.prod -f docker-compose.prod.yml up -d --build
```

3. 로그 확인:

```bash
docker compose --env-file .env.prod -f docker-compose.prod.yml logs -f app
```

4. 종료:

```bash
docker compose --env-file .env.prod -f docker-compose.prod.yml down
```

### 9.4 운영 주의사항

- 현재 구성은 **테스트 서버 없이 바로 배포**하는 전제를 반영한 최소 구성입니다.
- 추후 운영 안정화 단계에서 권장:
  - DB 백업 정책 추가
  - HTTPS/리버스 프록시(Nginx) 추가
  - 앱/DB 분리 배포 또는 Managed DB 전환

---

운영 원칙 한 줄 요약:
**생각은 문서로, 실행은 작업카드로, 완료는 검증으로 증명한다.**
