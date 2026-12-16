# DevConnect Lab 01 - Group A

Simple Spring Boot API for developers and projects.

## Setup

1. Create a PostgreSQL database named `devconnecta`.
2. Set `DB_USERNAME` and `DB_PASSWORD` in your terminal. Set `DB_URL` only if the URL differs.
3. Run `./mvnw spring-boot:run`.
4. Add skills directly in PostgreSQL before sending skill IDs in a request.

```sql
insert into skills (name, category) values ('Java', 'Backend');
insert into skills (name, category) values ('Spring Boot', 'Backend');
```

## Endpoints

| Method | Endpoint | Purpose |
| --- | --- | --- |
| GET | `/api/v1/developers` | List developers |
| GET | `/api/v1/developers/{id}` | Get one developer |
| GET | `/api/v1/developers/search?skill=Java` | Search developers by skill |
| POST | `/api/v1/developers` | Create developer |
| PUT | `/api/v1/developers/{id}` | Replace developer |
| PATCH | `/api/v1/developers/{id}` | Update supplied developer fields |
| GET | `/api/v1/projects` | List projects |
| GET | `/api/v1/projects/{id}` | Get one project |
| GET | `/api/v1/projects/search?skill=Java` | Search projects by skill |
| GET | `/api/v1/projects/developers/{id}` | Get projects owned by a developer |
| POST | `/api/v1/projects` | Create project |
| PUT | `/api/v1/projects/{id}` | Replace project |
| PATCH | `/api/v1/projects/{id}` | Update supplied project fields |

## Fields

Developer create and PUT use `name`, `email`, `phoneNumber`, `bio`, `githubUrl`, `linkedinUrl`, `yearsOfExperience`, and `skillIds`. Developer PATCH accepts the same fields and changes only non-null values.

Project create and PUT use `projectTitle`, `description`, `ownerId`, `githubUrl`, and `techStackIds`. Project PATCH accepts the same fields and changes only non-null values.

`skillIds` and `techStackIds` contain existing skill IDs. Responses return IDs, plain skill names, timestamps, and owner IDs. They never return entity graphs.

For PATCH, omitted and explicit `null` values are both left unchanged. Send an empty array to clear skills or tech stack.

## Requests and checks

Import `DevConnect.postman_collection.json`. It creates a developer and project, reads them, runs both searches, uses PUT and PATCH, and can be used to check unknown IDs and duplicate developers. The project compiles with Maven. Local PostgreSQL API calls need your own database credentials before submission.
