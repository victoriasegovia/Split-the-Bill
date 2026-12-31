# Split-the-Bill (Work in Progress 🚧)

This project is a simplified version of an expense-sharing application, developed as an academic exercise. The primary focus is to demonstrate a **Pure Hexagonal Architecture** (Ports and Adapters) and clean code principles.

## Project Overview
The goal is to apply modern software design patterns in a controlled environment:
* **Pure Hexagonal Architecture:** Strict separation between business logic and technical implementation.
* **Basic DDD:** Implementation of Domain Entities and Repositories (intentionally omitting Value Objects, UUIDs, and Aggregate Roots for simplicity).
* **SOLID & OOP:** Strong adherence to Single Responsibility and Dependency Inversion.
* **KISS & DRY:** Focused on keeping the solution simple and avoiding unnecessary duplication.
* **Functional Programming:** Extensive use of Java Streams and functional paradigms for data mapping and transformations.
* **Decoupling:** Implementation of **Application DTOs** to ensure the Domain remains agnostic of the external layers.

## Tech Stack
* **Java 21+**
* **Spring Boot 3.x**
* **Gradle:** (Current roadmap: Modularizing the project into independent modules for each layer).
* **MySQL 8:** Local database running in a Podman container.
* **Testing:** JUnit 5 and Mockito for Unit and Mutation tests.

---

## Project Structure
The project follows a standard Hexagonal modular organization:

```text
src/main/java/com/yourpackage/splitthebill/
├── application/
│   ├── dto/                # Application Data Transfer Objects (Decoupling)
│   ├── mapper/             # Domain <-> DTO Mapping logic
│   ├── ports/
│   │   ├── inbound/        # Use Case interfaces (Input)
│   │   └── outbound/       # Repository interfaces (Output)
│   └── usecases/           # Application logic implementation
├── domain/
│   └── model/              # Pure Domain Entities (User, Group, Expense)
└── infrastructure/
    ├── adapters/
    │   ├── inbound/        # REST Controllers (Web Adapters)
    │   └── outbound/       # Persistence Adapters (JPA/Hibernate)
    ├── mappers/            # Request/Response to DTO Mappers
    └── config/             # Framework-specific configuration
```

---

## Configuration

The application is configured through environment variables. Their values are **never stored in the repository**: the code only references variable names.

Each environment has its own folder under `split-the-bill-backend/configs`, with an env file for that environment:

```text
split-the-bill-backend/configs/
├── local/   .db_env.example, docker-compose.yml, db/ (SQL scripts)
├── dev/     .db_env.example
├── pre/     .db_env.example
└── pro/     .db_env.example
```

Only the templates (`*.example`, without values) live in the repository. The real env files (`.db_env`) are gitignored and must never be committed.

### Variables

| Variable           | File      | Description                                          | Example        |
|--------------------|-----------|------------------------------------------------------|----------------|
| `DB_HOST`          | `.db_env` | MySQL host                                           | `localhost`    |
| `DB_PORT`          | `.db_env` | MySQL port                                           | `3306`         |
| `DB_NAME`          | `.db_env` | Database name                                        | `splitthebill` |
| `DB_USER`          | `.db_env` | Database user (secret)                               | — (required)   |
| `DB_PASSWORD`      | `.db_env` | Database password (secret)                           | — (required)   |
| `DB_ROOT_PASSWORD` | `.db_env` | MySQL root password, only for the local container    | — (required)   |
| `STB_ENV`          | —         | Environment whose `.db_env` is read: `local`, `dev`, `pre` or `pro` | `local`        |

`STB_ENV` is optional and not secret: if it is not set, the application uses `local`.

### Setup

1. Copy the template of the environment to `.db_env` in the same folder.
2. Fill in the real values.

```bash
cp split-the-bill-backend/configs/local/.db_env.example split-the-bill-backend/configs/local/.db_env
```

On startup the application reads `configs/${STB_ENV}/.db_env` automatically. A missing file is ignored, so variables can also be set directly in the environment. The path is relative to the `stb-backend` folder, which is the working directory of `./gradlew :stb-backend:bootRun`.

To run against another environment, set `STB_ENV`:

```bash
STB_ENV=dev ./gradlew :stb-backend:bootRun
```

### Local database (Podman)

Start MySQL passing the local env file:

```bash
podman compose -f split-the-bill-backend/configs/local/docker-compose.yml --env-file split-the-bill-backend/configs/local/.db_env up -d
```

On the first start with an empty volume, the scripts in `split-the-bill-backend/configs/local/db` run in order:

- `01_mysql-database.sql` configures the database.
- `02_mysql-schema.sql` creates the schema and indexes.
- `03_mysql-seed-data.sql` loads the sample data.

To start again from a clean database, remove the volume:

```bash
podman compose -f split-the-bill-backend/configs/local/docker-compose.yml down -v
```

---

## Run the proyect
```bash
# Clone the repository
git clone https://github.com/victoriasegovia/STEMFounding.git
cd STEMFounding
# Build the project (skipping tests for a faster first run)
./mvnw clean install -DskipTests
# Run the application
./mvnw spring-boot:run
```

---

## UML
```mermaid
classDiagram
    %% Capa de Dominio
    class Group {
        +Long id
        +String name
        +List<User> members
    }
    
    class User {
        +Long id
        +String name
    }
    
    class GroupRepository {
        +Optional<Group> save(Group group)
        +Optional<Group> findByName(String name)
        +List<Group> findAll()
        +List<User> findUsersByGroupId(Long groupId)
        +void addUserToGroup(Long groupId, Long userId)
        +void removeUserFromGroup(Long groupId, Long userId)
    }
    
    class UserRepository {
        +Optional<User> save(User user)
        +Optional<User> findById(Long id)
        +List<User> findAllById(List<Long> ids)
    }
    
    %% Capa de Aplicación
    class GroupDTO {
        +Long id
        +String name
        +List<Long> membersIds
    }
    
    class UserDTO {
        +Long id
        +String name
    }
    
    class GroupService {
        +GroupDTO createGroupUseCase(GroupDTO groupDTO)
        +List<GroupDTO> listGroupsUseCase()
        +void addUserToGroupUseCase(Long groupId, Long userId)
        +void removeUserFromGroupUseCase(Long groupId, Long userId)
    }
    
    class GroupUseCases {
        -GroupRepository groupRepository
        -UserRepository userRepository
    }
    
    class GroupDTOMapper {
        +GroupDTO domainToDTO(Group group)
        +Group dtoToDomain(GroupDTO dto, List<User> members)
    }
    
    %% Capa de Infraestructura
    class GroupController {
        -GroupService groupService
        -UserRepository userRepository
        +ResponseEntity<GroupResponse> create(GroupRequest request)
        +List<GroupResponse> list()
    }
    
    class GroupPersistanceAdapter {
        -JpaGroupRepository jpaGroupRepository
    }
    
    class UserPersistanceAdapter {
        -JpaUserRepository jpaUserRepository
    }
    
    %% Relaciones
    GroupUseCases ..|> GroupService : implements
    GroupPersistanceAdapter ..|> GroupRepository : implements
    UserPersistanceAdapter ..|> UserRepository : implements
    
    GroupController --> GroupService : uses
    GroupUseCases --> GroupRepository : uses
    GroupUseCases --> UserRepository : uses
    GroupController --> UserRepository : uses
    
    GroupUseCases --> GroupDTOMapper : uses
    GroupController --> GroupDTOMapper : uses (via RequestResponseMapper)
    
    Group --> User : contains
    GroupDTO --> UserDTO : references ids
    
    GroupRepository --> Group : manages
    UserRepository --> User : manages
    GroupService --> GroupDTO : uses
```

## Database Diagrama
```mermaid
erDiagram
    User {
        BIGINT id PK
        VARCHAR name
    }

    Group {
        BIGINT id PK
        VARCHAR name
    }

    GroupMember {
        BIGINT id PK
        BIGINT group_id FK
        BIGINT user_id FK
    }

    Expense {
        BIGINT id PK
        VARCHAR description
        DECIMAL amount

        BIGINT group_id FK
        BIGINT paid_by FK
    }

    User ||--o{ GroupMember : "belongs to"
    Group ||--o{ GroupMember : "has members"
    Group ||--o{ Expense : "contains"
    User ||--o{ Expense : "pays"
```

```mermaid
sequenceDiagram
    participant Client as Cliente (HTTP)
    participant Controller as GroupController (Infra)
    participant Mapper as RequestResponseMapper (Infra)
    participant Service as GroupService (App)
    participant UseCase as GroupUseCases (App)
    participant DTOMapper as GroupDTOMapper (App)
    participant UserRepo as UserRepository (Domain)
    participant GroupRepo as GroupRepository (Domain)
    participant UserAdapter as UserPersistanceAdapter (Infra)
    participant GroupAdapter as GroupPersistanceAdapter (Infra)
    participant DB as Base de Datos

    Client->>Controller: POST /api/groups (JSON)
    Controller->>Mapper: requestToDomainDTO(request)
    Mapper-->>Controller: GroupDTO
    Controller->>Service: createGroupUseCase(GroupDTO)
    Service->>UseCase: createGroupUseCase(GroupDTO)
    UseCase->>DTOMapper: dtoToDomain(GroupDTO, members)
    DTOMapper-->>UseCase: Group
    UseCase->>UserRepo: findAllById(membersIds)
    UserRepo->>UserAdapter: findAllById(membersIds)
    UserAdapter->>DB: SELECT users
    DB-->>UserAdapter: List<User>
    UserAdapter-->>UserRepo: List<User>
    UserRepo-->>UseCase: List<User>
    UseCase->>GroupRepo: save(Group)
    GroupRepo->>GroupAdapter: save(Group)
    GroupAdapter->>DB: INSERT group
    DB-->>GroupAdapter: Group (saved)
    GroupAdapter-->>GroupRepo: Group
    GroupRepo-->>UseCase: Group
    UseCase->>DTOMapper: domainToDTO(Group)
    DTOMapper-->>UseCase: GroupDTO
    UseCase-->>Service: GroupDTO
    Service-->>Controller: GroupDTO
    Controller->>Mapper: domainDTOToResponse(GroupDTO, memberNames)
    Mapper-->>Controller: GroupResponse
    Controller-->>Client: HTTP 201 (JSON GroupResponse)
```
