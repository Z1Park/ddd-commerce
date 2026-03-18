# DDD Commerce

커머스 도메인을 통해 Domain-Driven Design을 실제 구현해보는 프로젝트입니다.

## 목적

- 커머스 도메인에서 DDD 전술적 패턴(Aggregate, Entity, Value Object, Repository)을 직접 설계하고 구현
- 4계층 아키텍처(Presentation - Application - Domain - Infrastructure)를 적용하여 관심사 분리
- 도메인 모델의 불변식(Invariant)을 코드로 보장하는 연습

### AI 사용 범위

이 프로젝트에서 AI(Claude 등)는 **문서 작업과 테스트 코드 작성에 한해서만** 사용됩니다.
도메인 모델링, 아키텍처 설계, 비즈니스 로직 구현은 직접 수행합니다.

## 기술 스택

| 구분       | 기술                    |
|------------|-------------------------|
| Language   | Kotlin 2.2              |
| Framework  | Spring Boot 4.0         |
| Data       | Spring Data JPA         |
| Build      | Gradle (Kotlin DSL)     |
| Java       | 17                      |

## 아키텍처

```
Presentation → Application → Domain ← Infrastructure
```

| 계층             | 역할                          | 포함 요소                                    |
|------------------|-------------------------------|----------------------------------------------|
| Presentation     | 외부 요청/응답 처리           | Controller, Request/Response DTO             |
| Application      | 유즈케이스 조합, 트랜잭션     | Service, Command/Query/Result DTO            |
| Domain           | 순수 비즈니스 로직            | Aggregate Root, Entity, Value Object, Enum   |
| Infrastructure   | 외부 시스템 연동              | Repository 구현, JPA Entity, Converter       |

### 의존 방향

- 상위 계층은 하위 계층에 의존하되, **Domain 계층은 어디에도 의존하지 않음**
- Infrastructure는 Domain의 Repository 인터페이스를 구현 (의존성 역전)
- 도메인 모델의 생존 범위는 Application과 Domain 계층으로 한정

## DDD 원칙

이 프로젝트에서 적용하는 DDD 전술적 패턴입니다.

### Aggregate 단위 설계

- Aggregate Root를 통해서만 내부 Entity/VO에 접근
- Repository는 Aggregate Root 단위로 저장/조회
- 외부에서 내부 Entity나 VO에 직접 접근하지 않음

### Private 생성자 + 팩토리 메서드

- 도메인 모델의 생성자는 `private`으로 선언
- `create`: 새로운 Aggregate 생성 시 사용, 불변식 검증 포함
- `reconstitute`: DB → Domain 복원 전용, 불변식 검증 생략

### 불변식 선검증 (Validate-Before-Mutate)

- 상태를 변경하기 **전에** 불변식이 깨지지 않는지 검증
- 생성 시점과 비즈니스 로직 호출 시점 모두 적용

### 비즈니스 로직 캡슐화

- 모든 비즈니스 규칙은 도메인 모델 내부에 캡슐화
- Application 계층은 도메인 로직을 조합할 뿐, 직접 비즈니스 판단을 하지 않음

### 계층 간 DTO 변환

- DTO 간 변환은 팩토리 메서드 패턴으로 DTO 내부에 작성
- 변환 방향은 계층 의존 관계를 따름 (상위 계층의 DTO가 하위 계층을 알고 변환)

## 프로젝트 구조

```
src/main/kotlin/com/abear/windly/dddcommerce/
├── application/          # 유즈케이스, Command/Result DTO
│   ├── product/
│   └── user/
├── domain/               # Aggregate Root, Entity, VO, Repository 인터페이스
│   ├── product/
│   └── user/
└── infrastructure/       # Repository 구현, JPA Entity, Converter
    ├── product/
    ├── user/
    └── converter/
```
