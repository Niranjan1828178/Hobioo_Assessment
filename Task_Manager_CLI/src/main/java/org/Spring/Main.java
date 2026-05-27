package org.Spring;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        FileHandler fileHandler = new FileHandler();

        List<Task> loadedTasks = fileHandler.loadTasks();
        taskManager.setTasks(loadedTasks);

        System.out.println();
        System.out.println("+-------------------------------------------+");
        System.out.println("|       TASK MANAGER APPLICATION             |");
        System.out.println("+-------------------------------------------+");
        System.out.println();

        boolean running = true;

        while (running) {
            // Display Menu
            System.out.println("+---------------------------------------+");
            System.out.println("|             MAIN MENU                 |");
            System.out.println("+---------------------------------------+");
            System.out.println("|  1. Add Task                          |");
            System.out.println("|  2. List Tasks                        |");
            System.out.println("|  3. Mark Task Done                    |");
            System.out.println("|  4. Delete Task                       |");
            System.out.println("|  5. Exit                              |");
            System.out.println("+---------------------------------------+");
            System.out.print("Enter your choice (1-5): ");

            //  Validate input
            if (!scanner.hasNextInt()) {
                System.out.println(">> Invalid input. Please enter a number between 1 and 5.");
                System.out.println();
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    // Add Task
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine().trim();

                    if (title.isEmpty()) {
                        System.out.println(">> Title cannot be empty.");
                        System.out.println();
                        break;
                    }

                    String priority = readPriority(scanner);
                    taskManager.addTask(title, priority);
                    fileHandler.saveTasks(taskManager.getTasks());
                    break;

                case 2:
                    // Displaying List Tasks
                    taskManager.listTasks();
                    break;

                case 3:
                    // Mark Task Done
                    System.out.print("Enter task ID to mark as done: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println(">> Invalid ID.");
                        System.out.println();
                        scanner.next();
                        break;
                    }
                    int doneId = scanner.nextInt();
                    scanner.nextLine();
                    taskManager.markTaskDone(doneId);
                    fileHandler.saveTasks(taskManager.getTasks());
                    break;

                case 4:
                    // Delete Task
                    System.out.print("Enter task ID to delete: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println(">> Invalid ID.");
                        System.out.println();
                        scanner.next();
                        break;
                    }
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();
                    taskManager.deleteTask(deleteId);
                    fileHandler.saveTasks(taskManager.getTasks());
                    break;

                case 5:
                    // EXIT
                    fileHandler.saveTasks(taskManager.getTasks());
                    System.out.println();
                    System.out.println(">> Goodbye! Your tasks have been saved.");
                    running = false;
                    break;

                default:
                    System.out.println(">> Invalid choice. Please select 1-5.");
                    System.out.println();
                    break;
            }
        }

        scanner.close();
    }

    // Helper: read and validate priority

    private static String readPriority(Scanner scanner) {
        while (true) {
            System.out.println("Select priority:");
            System.out.println("   1. High");
            System.out.println("   2. Medium");
            System.out.println("   3. Low");
            System.out.print("Enter choice (1-3): ");

            if (!scanner.hasNextInt()) {
                System.out.println(">> Invalid input. Try again.");
                System.out.println();
                scanner.next();
                continue;
            }

            int priorityChoice = scanner.nextInt();
            scanner.nextLine();

            switch (priorityChoice) {
                case 1:
                    return "High";
                case 2:
                    return "Medium";
                case 3:
                    return "Low";
                default:
                    System.out.println(">> Invalid choice. Defaulting to Medium.");
                    System.out.println();
                    return "Medium";
            }
        }
    }
}
