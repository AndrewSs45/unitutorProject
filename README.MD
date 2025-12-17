# UniTutor

## Introduction and Objective

UniTutor is an institutional application designed to **strengthen academic support** at "X" University. Its goal is to reduce student dropout rates and improve academic performance by connecting students with tutors or interns to offer support in an accessible and organized way.

---

## Product Scope

The UniTutor system focuses on managing personalized and flexible tutoring sessions.

### Key Features

- **Tutoring Session Scheduling:** Creation and management of individual or group sessions. Students can request tutoring based on subject and availability.
- **Availability Management:** Module for tutors to register, edit, and manage their available schedules.
- **Tutoring Assignment:** Automatic or manual assignment of tutors based on subject and schedule.
- **Notifications and Reminders:** Alert system for confirmations, changes, and session reminders.
- **User Management:** Registration, authentication, and role differentiation (student and tutor).

### User Roles

| Role | Main Function |
|:---|:---|
| Student | Register, search for tutors, schedule, and cancel tutoring sessions. |
| Tutor | Manage availability, accept or reject tutoring sessions. |

---

## Development Environment

| Component | Detail |
|:---|:---|
| Paradigm | Object-Oriented Programming (OOP) |
| Primary Language | Java |
| IDE | IntelliJ IDEA |
| Methodology | Scrum |
| Version Control | Git |
| Repository Platform | GitLab |
| Product Type | Console interface with menus |

---

## Architecture and Design

### Class Model

- **User (Base Class):** `id`, `name`, `email`, `password`.
- **Student / Tutor:** Inherit from `User` with specific attributes.
- **TutoringSession (Tutoria):** `id`, `status`, `date`.
- **Schedule (Horario):** `day`, `startTime`, `endTime`.
- **Feedback:** `score`, `comment`.
- **Notification:** Messages sent to users.

### Software Architecture

- **Layered Architecture:** Separation between presentation, business logic, and data access layers.
- **Client-Server:** Allows multiple clients connected to a central server.

### Database

Main Tables:

- `User` (Student, Tutor)
- `TutoringSession`, `Schedule`, `Subject`
- `Feedback`, `Notification`

---

## Coding Conventions

### Java

- **Naming:**
  - Classes: `PascalCase`
  - Methods/Variables: `camelCase`
  - Constants: `UPPERCASE\_WITH\_UNDERSCORES`
  - Packages: `lowercase`
- **Formatting:**
  - Indentation: 4 spaces
  - Maximum line length: 100 characters
  - Braces on the same line
- **Class Order:** Private attributes $\rightarrow$ Constructors $\rightarrow$ Public methods $\rightarrow$ Private methods $\rightarrow$ Static methods

### Git

Commit Format: `<type>: <short description in English>`

| Type | Description | Example |
|:---|:---|:---|
| `feat` | New feature | `feat: add tutor availability module` |
| `fix` | Error correction | `fix: correct null pointer in SessionService` |
| `refactor` | Restructuring without changing logic | `refactor: simplify logic in SessionAssigner` |
| `docs` | Documentation | `docs: update README with navigation flow` |
| `test` | Tests | `test: add unit tests for TutorService` |
| `chore` | Minor tasks | `chore: update dependencies and clean build` |

---

## UniTutor Package Structure

* **`unitutor`**
    * ### `ui` // Console Interface
        * `ConsoleUI`
        * `Menus`
        * `Main`
    * ### `service` // Business Logic Layer
        * `TutoringService`
        * `TutorService`
        * `UserService`
        * `ReportService`
    * ### `repository` // Data Access Layer
        * `UserRepository`
        * `TutoringRepository`
        * `SubjectRepository`
        * `...`
    * ### `data`
        * #### `impl` // Database Implementation
            * `UserRepositoryImpl`
            * `TutoringRepositoryImpl` // e.g., using files, JDBC, or embedded DB
            * `...`
        * `DatabaseManager` (For handling DB connection/configuration)
    * ### `model` // Domain Model
        * `User`
        * `Student`
        * `Tutor`
        * `...`
    * ### `util` // Utilities
        * `Validator`
        * `Exceptions`

---

## Non-Functional Requirements

- **Performance:** Response time $\le$ 2 seconds.
- **Usability:** Clear and understandable console interface.
- **Maintainability:** Organized and documented code to facilitate future improvements.

## Advanced Architecture

UniTutor is designed with **modern software engineering principles** to ensure scalability, maintainability, and clear code structure.

- **Object-Oriented Programming (OOP):** Models users, tutors, sessions, and schedules as objects with specific attributes and behaviors, allowing easy future extensions.
- **Layered Architecture:**
  1. **Presentation Layer:** Console interface (`unitutor.ui`)
  2. **Business Logic Layer:** Services (`unitutor.service`)
  3. **Data Access Layer:** Repositories (`unitutor.repository` and `unitutor.data`)
- **Client-Server Model:** Supports multiple users connecting to a central system, simulating a real multi-user environment.
- **Future Improvements:** Integration with Spring Boot, MySQL/PostgreSQL, REST APIs, and graphical frontend (JavaFX or React).
- **Benefits:** Scalable, testable, and maintainable with organized and documented code.

---

## System Metrics (Simulated)

| Metric                             | Value |
|----------------------------------|-------|
| Average system response time      | ≤ 2s |
| Completed sessions                 | 95%  |
| Average feedback score             | 4.5/5 |
| Registered users                   | 50 students, 10 tutors |
| Tutoring sessions per month        | 150 |
| Notifications sent per week        | ~200 |

---

## Installation and Example Run

1. Clone the repository:
```bash
git clone https://gitlab.com/username/unitutor.git