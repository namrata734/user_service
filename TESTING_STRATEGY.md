# Testing Strategy (UserService)

This note summarizes the main types of tests and a practical strategy for this service.

## 1) Unit Tests
- Purpose: Test a single class in isolation (business logic only).
- Tools: JUnit 5 + Mockito.
- Fast, cheap, and should run on every change.
- Examples here:
  - `MemberShipService`: success paths, invalid role, missing user, Feign 404.
  - `UserService`: role routing, invalid role, missing user.

## 2) Integration Tests
- Purpose: Verify multiple layers together (service + repository + DB).
- Tools: `@DataJpaTest`, `@SpringBootTest`, Testcontainers or H2.
- Catches wiring, JPA mappings, and configuration issues.
- Examples here:
  - `CoachRepository`/`StudentRepository` save + find.
  - `MemberShipService` with a real DB (no mocks).

## 3) Web/API Tests
- Purpose: Validate controller mappings, request/response shapes, and HTTP codes.
- Tools: `@WebMvcTest` + `MockMvc` or `@SpringBootTest` + `TestRestTemplate`.
- Examples here:
  - `POST /membership` returns 200 and JSON body.
  - Invalid role returns 400 via `GlobalException`.

## 4) Contract Tests (Microservices)
- Purpose: Ensure Institute service API does not drift.
- Tools: Spring Cloud Contract or Pact.
- Example:
  - `GET /getInstitute/{id}` response shape remains stable.

## 5) End-to-End Tests (Optional)
- Purpose: Full system validation (all services + DB).
- Tools: Postman/Newman or custom scripts.
- Slowest, but best for release confidence.

## Recommended Mix (Practical)
- 70–80% unit tests
- 15–25% integration tests
- A few API tests
- Optional contract tests if both services are owned by your team

## Suggested Next Steps for This Repo
1) Add unit tests for `UserService`.
2) Add `@WebMvcTest` for `MembershipController`.
3) Add `@DataJpaTest` for repositories (if DB mapping is important).
