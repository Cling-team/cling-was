# package rules

상태: `draft`

## 금지 구조
전역 레이어 패키지 구조를 만들지 않는다.
- `controller/`
- `service/`
- `repository/`
- `entity/`
- `dto/`

## 허용 구조
모듈 내부는 아래 구조를 따른다.

```text
{module}/
  api/
  application/
  domain/
  infrastructure/
```

## 레이어 책임
- `api`: Controller, Request/Response DTO, 입력 검증
- `application`: 유스케이스, 트랜잭션 경계, command/query/result
- `domain`: 핵심 정책, 엔티티/값객체, 상태 변화 규칙
- `infrastructure`: DB/외부 연동 구현체

## 모듈 간 규칙
- 모듈 외부 클래스 직접 참조를 최소화한다.
- 가능하면 이벤트 기반 연동을 우선한다.
- DTO와 Entity를 혼용하지 않는다.
- `domain` 레이어에 Spring Web 의존성을 넣지 않는다.

