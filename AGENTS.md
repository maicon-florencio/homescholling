# AGENTS.md — homescholling

## Project Overview

| Property | Value |
|----------|-------|
| Spring Boot | 4.1.1 |
| Java | 25 |
| Packaging | `war` |
| Dependencies | Spring Web, SpringDoc OpenAPI |
| Build | Maven Wrapper (`mvnw`/`mvnw.cmd`) |

**No JPA, no database, no hexagonal modules yet** — minimal starter project.

---

## Common Commands

Run from project root (`C:\my-projects\homescholling`):

```bash
# Build & test
./mvnw clean verify          # Full build + tests
./mvnw test                  # Unit tests only
./mvnw clean package -DskipTests  # Package without tests

# Run application
./mvnw spring-boot:run       # Dev mode (devtools enabled)

# Code generation (when MapStruct/Lombok added)
./mvnw compile               # Generates sources in target/
```

**Wrapper scripts:** Use `./mvnw` (Linux/macOS) or `mvnw.cmd` (Windows).

---

## Architecture (Target)

This project follows **Hexagonal/Ports & Adapters** organized in bounded modules under `src/main/java/br/com/homescholling/usecase/`:

```
usecase/
├── common/                   # Shared, cross-module code
│   └── pagination/           # PageRequest, PageResponse, dto/PageResponseDto
├── academic/                 # Bounded module (academic domain)
│   ├── person/
│   │   ├── adapter/
│   │   │   ├── driven/       # Output: DB (persistence adapter, JPA repository)
│   │   │   └── external/     # Input: controllers, DTOs
│   │   │       ├── controller/
│   │   │       └── dto/
│   │   ├── converter/        # Model ↔ Entity
│   │   ├── entity/           # JPA entities
│   │   ├── enumeration/      # Module-specific enums
│   │   ├── model/            # Domain models (pure Java)
│   │   ├── port/
│   │   │   ├── in/           # Input ports
│   │   │   └── out/          # Output ports
│   │   └── service/          # Use cases / application services
│   ├── classroom/            # Same internal structure
│   ├── enrollment/           # Same internal structure
│   └── enrollmentassignment/ # Same internal structure
└── <other-module>/           # Future modules follow the same shape
```

Every new context is created inside a bounded module (e.g. `academic`) following the exact same internal structure.

**Module isolation:** Avoid direct cross-module dependencies; use ports.

---

## Current State (as of 2026-10-03)

- Only base Spring Boot app exists (`Application.java`, `ServletInitializer.java`)
- No `usecase/` directory yet
- No JPA dependency — entities will be plain Java records/classes until JPA added
- No tests beyond generated `ApplicationTests.java`

---

## Creating New Context (e.g., `person` inside `academic`)

1. Create the directory structure under `src/main/java/br/com/homescholling/usecase/<module>/<context>/`
   (ex.: `usecase/academic/person/`)
2. Start with `model/` (domain model) — pure Java, no framework annotations
3. Add `entity/` with JPA mappings when persistence is needed
4. Add `port/in`, `port/out`, `service/`, `converter/`, `adapter/driven`, `adapter/external` as needed
5. Tests mirror the structure under `src/test/.../usecase/<module>/<context>/`
   (ex.: `src/test/.../usecase/academic/person/service/PersonServiceTest.java`)

---

## Key Conventions

1. **Java 25** — use latest language features (records, pattern matching, etc.)
2. **Model ≠ Entity ≠ DTO** — separate representations; convert explicitly
3. **Controllers** in `adapter/external/controller/` — thin, no business logic
4. **Services** in `service/` — use cases, orchestration, business rules
5. **Ports** in `port/` — interfaces with technology-agnostic names (see Naming Conventions below)
6. **Driven Adapters** in `adapter/driven/` — concrete implementations
7. **Converters** in `converter/` — MapStruct (when added) or manual
8. **No parallel architectures** — don't create `domain/application/infrastructure` alongside `usecase/`

---

## Naming Conventions (Ports & Adapters)

Apply these suffixes consistently across **all** contexts inside their bounded modules (`academic/person`, `academic/enrollment`, `academic/classroom`, `academic/enrollmentassignment`, ...):

| Element | Package | Pattern | Example |
|---------|---------|---------|---------|
| Input port | `port/in/` | `<Context>InputPort` | `PersonInputPort` |
| Output port | `port/out/` | `<Context>OutputPort` | `PersonOutputPort` |
| Driven adapter (DB) | `adapter/driven/` | `<Context>PersistenceAdapter` | `PersonPersistenceAdapter` |
| Spring Data repository | `adapter/driven/` | `<Context>JpaRepository` | `PersonJpaRepository` |
| Converter | `converter/` | `<Context>Converter` | `PersonConverter` |
| Application service | `service/` | `<Context>Service` | `PersonService` |

**Reference flow** (`academic/person` context):

```
PersonInputPort (port/in)
    → PersonService (service)
        → PersonOutputPort (port/out)
            → PersonPersistenceAdapter (adapter/driven)
                → PersonJpaRepository (adapter/driven / Spring Data)
                → PersonConverter (converter)  [Model ↔ Entity]
```

Notes:
- Ports are interfaces named by role (`InputPort` / `OutputPort`), never by technology.
- Do **not** name ports `Repository` or `UseCase`; use `OutputPort` / `InputPort`.
- `JpaRepository` is a Spring Data detail and keeps its name — it is not a port.
- All code identifiers and file names must be in **English**.

### REST Route Convention

Controller base routes follow the pattern **`/v1/api/<context>`**, using the **singular** context name:

| Controller | Base route | Example endpoint |
|------------|-----------|------------------|
| `PersonController` | `/v1/api/person` | `POST /v1/api/person` |

Rules:
- Always include the version prefix `v1/api` (version first, then `api`).
- Use the **singular** resource name (`person`, not `persons`).
- The context name in the route matches the context name in `usecase/<module>/<context>/`.
- The `Location` header of a created resource must use the same base route (e.g. `/v1/api/person/{id}`).

### Pagination Convention

All list endpoints use the shared, technology-agnostic pagination types in `usecase/common/pagination/`:

| Type | Purpose |
|------|---------|
| `PageRequest` | `page`, `size`, `sort`, `allowedSortFields` — reusable by every context |
| `PageResponse<T>` | `content`, `page`, `size`, `totalElements`, `totalPages` |
| `dto/PageResponseDto<T>` | Generic REST response DTO; build with `PageResponseDto.from(response)` |

Defaults and limits:
- `page` default **0**; `size` default **10**, maximum **100**.
- `sort` default **`id`**; validated against a whitelist of allowed fields supplied by the calling context.
- Whitelist lives in the controller as `Set<String> ALLOWED_SORT_FIELDS` and is passed into `PageRequest`.
- Domain ports and services must **not** use `org.springframework.data.domain.Page` — conversion to Spring Data `PageRequest`/`Sort` happens only in the persistence adapter.

Example endpoint: `GET /v1/api/person?page=0&size=10&sort=id`.

### Update Endpoint Convention (PUT and PATCH)

Both update verbs — **`@PutMapping`** (full replacement) and **`@PatchMapping`** (partial update) — return
**no body** and use HTTP **204 No Content**:

- Controller signature for both: `ResponseEntity<Void>` with `return ResponseEntity.noContent().build();`
- The input port and service may still return the updated domain model — only the HTTP layer discards it.
- When the submitted data equals the current state, the service returns the current model without calling
  `save` or duplicate checks; the controller still responds `204`.
- Do not return the updated object in the response body, for either verb.

Examples:
- `PUT /v1/api/classroom/{id}` → `204 No Content`
- `PATCH /v1/api/classroom/{id}` → `204 No Content`

### Timestamp Convention (no external auditing)

We deliberately **do not** use Spring Data JPA Auditing (`@EnableJpaAuditing`, `@LastModifiedDate`, etc.).
Timestamp control stays in our own code so that changing persistence technology does not affect it.

Rule: **the application service is responsible for refreshing `updateDate` immediately before calling
the output port's `save`.**

```java
// in <Context>Service, every action that persists:
return repository.save(model.withUpdate());   // withUpdate() sets updateDate = LocalDateTime.now()
```

- Every model with an `updateDate` field exposes `withUpdate()` (returns a new immutable record with a fresh timestamp).
- Factory methods (`newInstance`, `update`, `finish`) also set the timestamp, and the service re-applies
  `withUpdate()` before `save` as the single point of truth at the persistence boundary.
- `createDate` (e.g. `EnrollmentAssignment`) is set by the `newInstance` factory at creation time.
- The `updateTimestamp()` helper on entities remains available for manual use, but the service is the
  canonical place where the timestamp is refreshed.

---

## IDE Setup

- Import as Maven project
- Enable Annotation Processing (for future MapStruct/Lombok)
- Java SDK: 25
# Diretrizes do Projeto

## Stack Tecnológica
- **Linguagem:** Java
- **Versão:** 25 (FIXA - Não alterar)

## Regras de Modificação
1. Arquivos de configuração de build (`pom.xml` / `build.gradle`) são LER APENAS no que tange à versão do SDK.
2. Não utilize sintaxes ou APIs introduzidas em versões superiores a Java [22].