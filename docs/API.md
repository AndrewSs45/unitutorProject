# UniTutor REST API Documentation

Base URL: `http://localhost:8080`

## Health Check

| Method | Path         | Description     |
|--------|--------------|-----------------|
| GET    | `/api/health`  | Server status   |

## Students (`/api/estudiantes`)

| Method | Path               | Description       |
|--------|--------------------|-------------------|
| GET    | `/api/estudiantes`   | List all students |
| POST   | `/api/estudiantes`   | Create a student  |
| PUT    | `/api/estudiantes`   | Update a student  |
| DELETE | `/api/estudiantes`   | Delete a student  |

**Student model:**
| Field    | Type   | Description |
|----------|--------|-------------|
| id       | int    | Primary key |
| nombre   | string | Full name   |
| email    | string | Email       |
| telefono | string | Phone       |

## Tutors (`/api/tutores`)

| Method | Path         | Description    |
|--------|--------------|----------------|
| GET    | `/api/tutores` | List all tutors |
| POST   | `/api/tutores` | Create a tutor  |
| PUT    | `/api/tutores` | Update a tutor  |
| DELETE | `/api/tutores` | Delete a tutor  |

**Tutor model:**
| Field      | Type   | Description |
|------------|--------|-------------|
| id         | int    | Primary key |
| nombre     | string | Full name   |
| email      | string | Email       |
| telefono   | string | Phone       |
| materia_id | int    | Subject ID  |

## Subjects (`/api/materias`)

| Method | Path           | Description      |
|--------|----------------|------------------|
| GET    | `/api/materias`  | List all subjects |
| POST   | `/api/materias`  | Create a subject  |
| PUT    | `/api/materias`  | Update a subject  |
| DELETE | `/api/materias`  | Delete a subject  |

**Subject model:**
| Field       | Type   | Description |
|-------------|--------|-------------|
| id          | int    | Primary key |
| nombre      | string | Name        |
| descripcion | string | Description |

## Availability (`/api/disponibilidad`)

| Method | Path                 | Description            |
|--------|----------------------|------------------------|
| GET    | `/api/disponibilidad`  | List availability      |
| POST   | `/api/disponibilidad`  | Create availability    |
| DELETE | `/api/disponibilidad`  | Delete availability    |

**Availability model:**
| Field       | Type   | Description |
|-------------|--------|-------------|
| id          | int    | Primary key |
| tutor_id    | int    | Tutor ID    |
| dia_semana  | string | Day of week |
| hora_inicio | string | Start time  |
| hora_fin    | string | End time    |

## Tutoring Sessions (`/api/tutorias`)

| Method | Path            | Description       |
|--------|-----------------|-------------------|
| GET    | `/api/tutorias`   | List sessions     |
| POST   | `/api/tutorias`   | Create session    |
| PUT    | `/api/tutorias`   | Update session    |
| DELETE | `/api/tutorias`   | Delete session    |

**Tutoring model:**
| Field         | Type   | Description |
|---------------|--------|-------------|
| id            | int    | Primary key |
| estudiante_id | int    | Student ID  |
| tutor_id      | int    | Tutor ID    |
| materia_id    | int    | Subject ID  |
| subject       | string | Topic       |
| status        | string | Status      |
| fecha         | string | Date        |
| hora          | string | Time        |

## Feedback (`/api/feedback`)

| Method | Path            | Description       |
|--------|-----------------|-------------------|
| GET    | `/api/feedback`   | List all feedback |
| POST   | `/api/feedback`   | Submit feedback   |

**Feedback model:**
| Field      | Type   | Description |
|------------|--------|-------------|
| id         | int    | Primary key |
| tutoria_id | int    | Tutoring ID |
| puntaje    | int    | Score (1-5) |
| comentario | string | Comment     |
