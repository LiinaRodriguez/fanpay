# CLAUDE.md

Rules and context for AI assistants working on this repo. Edit freely.

## Project

Fan Pay: a Spring Boot 4 / Java 21 REST API where users register, get a token wallet
(with a welcome bonus), buy tokens, and gift tokens to other users.

- Build: `./gradlew compileJava` / run: `./gradlew bootRun`
- DB: in-memory H2 (`create-drop`), console at `/h2-console`
- Tests are currently disabled in `build.gradle` (`tasks.withType(Test) { enabled = false }`)

## Architecture (hexagonal)

- `domain/` — plain models, repository interfaces, `TokenCalculator`. No Spring or JPA here.
- `application/` — use cases (one class per action, `execute(...)` method), DTOs, DTO mappers.
- `infra/` — controllers (`web/`), JPA entities + repo implementations (`persistence/`), config, security.

New features follow the same path: domain interface → use case → infra implementation → controller.

## Conventions

- Constructor injection (explicit constructor or Lombok `@RequiredArgsConstructor`).
- Lombok `@Data` on models, DTOs and entities.
- Mappers are static utility classes; keep domain↔entity mapping in `infra/persistence/mapper`
  and domain↔DTO mapping in `application/mapper`.
- Money/token amounts use `BigDecimal`.

## My rules

- Never commit (or push) without asking me first.
- Never mention Claude or Anthropic in commit messages, PR descriptions, or code comments.
- Never add Claude or Anthropic as a co-author or contributor (no `Co-Authored-By` lines,
  no "Generated with Claude Code" footers).
