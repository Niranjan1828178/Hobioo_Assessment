# Task Manager CLI

A simple Java console application for managing tasks.

## What this project does

- Adds tasks with a title and priority.
- Lists all tasks with their status.
- Marks tasks as done.
- Deletes tasks by ID.
- Saves task data to `tasks.json` so the list persists between runs.

## Project basics

- Java application with a console menu.
- Uses Jackson to read and write JSON.
- Built with Maven.
- Main code lives in `src/main/java/org/Spring/`.

## Run

Requirements:
- Java 11+
- Maven

Commands:

```bash
cd Task_Manager_CLI
mvn clean package
java -jar target/Task_Manager_CLI-1.0-SNAPSHOT.jar
```

## Notes

- `tasks.json` is generated automatically on first run.
- Task changes are saved after each action.
- If `tasks.json` cannot be read, the app starts with an empty list.
