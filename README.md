# Taskm

Taskm is a web application for managing personal task lists. Sign in to create tasks, filter them by status or search by title, and export a list as CSV.

## How Taskm works

The repository includes a Spring Boot backend and compiled Vue assets under `src/main/resources/static/`. Spring Security handles authentication. The task controller provides creation, updates, deletion, title search, status filtering, and CSV export under `/task`. MyBatis maps database operations through XML files in `src/main/resources/mapper/`.

## Running the backend and bundled interface

Use JDK 21 and Maven. Configure `DATASOURCE_URL`, `DATASOURCE_USER` and `DATASOURCE_PASSWORD` in the environment. The configured driver is PostgreSQL. The MySQL dependency alone does not switch drivers.

The repository does not include a schema initialization script. You need an existing database compatible with `TaskMapper.xml` and `UserMapper.xml` to use the account and task workflows.

Run `mvn spring-boot:run` from the project root and open `http://localhost:8080` with the default port. To package the application, run `mvn clean package` and then `java -jar target/Taskm-0.0.1-SNAPSHOT.jar`.

The Vue source and npm manifest are absent from this snapshot. Rebuilding the interface requires the original frontend project.

## Request flow

The bundled interface calls Spring MVC controllers. The service layer resolves the signed-in username and passes it to a MyBatis DAO. The corresponding SQL lives in [TaskMapper.xml](src/main/resources/mapper/TaskMapper.xml) and [UserMapper.xml](src/main/resources/mapper/UserMapper.xml).

For example, opening a single task requires both its identifier and the current username. The update and delete statements use both values as well. This distinction matters when testing with two accounts.

| Action | Controller route | Behavior |
| --- | --- | --- |
| List | `GET /task/alltask` | Return tasks for the current username. |
| Open | `GET /task/id/{id}` | Find one owned task. |
| Search | `/task/search/{search}` | Match part of the task title. |
| Filter | `GET /task/taskStatus/{taskStatus}` | Match the stored task status. |
| Edit | `POST /task/create`, `PUT /task/update`, `DELETE /task/delete` | Create, revise or remove a task. |
| Export | `GET /task/export` | Generate a UTF-8 CSV using Apache Commons CSV. |

## Database expectations

The mapper files expect `users` and `tasks` tables. A task insert supplies a title, status, description and username. Updates also write the beginning and ending times and refresh the modification timestamp. Check generated identifiers, column names and defaults against the XML before pointing the application at an existing database.

## Manual verification

1. Use two disposable accounts. Create two tasks with distinct titles under the first account.
2. Search for part of one title, change its status and verify the corresponding filter.
3. Sign in as the other account. Confirm that the first account’s tasks are absent from both the list and the CSV.
4. Return to the first account, delete one task and refresh to check persistence.

**Known limitation.** The controller accepts a creation-time value at `/task/createdAt/{createdAt}`. The current `findAllByCreatedAt` query only restricts the username. It can therefore return tasks from outside the requested time.
