package org.Spring;

import java.util.ArrayList;
import java.util.List;


public class TaskManager {

    private final List<Task> tasks;
    private int nextId;

    public TaskManager() {
        this.tasks = new ArrayList<>();
        this.nextId = 1;
    }

    // Setter for initial data
    public void setTasks(List<Task> loadedTasks) {
        tasks.clear();
        tasks.addAll(loadedTasks);
        recalculateNextId();
    }


    public List<Task> getTasks() {
        return tasks;
    }

    // 1. Add Task

    public void addTask(String title, String priority) {
        Task task = new Task(nextId, title, priority);
        tasks.add(task);
        System.out.println(">> Task added: " + task);
        nextId++;
    }

    //  2. List Tasks (sorted by priority)
    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println(">> No tasks found. Add a task to get started!");
            return;
        }


        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort((t1, t2) -> Integer.compare(priorityWeight(t1), priorityWeight(t2)));


        String rowFormat = "| %-4s | %-30s | %-10s | %-10s |%n";

        String separator = "+" + "-".repeat(6)
                         + "+" + "-".repeat(32)
                         + "+" + "-".repeat(12)
                         + "+" + "-".repeat(12) + "+";

        System.out.println();
        System.out.println("TASK LIST");
        System.out.println(separator);
        System.out.printf(rowFormat, "ID", "Title", "Priority", "Status");
        System.out.println(separator);

        for (Task task : sorted) {
            String status = task.isCompleted() ? "Done" : "Pending";
            System.out.printf(rowFormat, task.getId(), task.getTitle(), task.getPriority(), status);
        }

        System.out.println(separator);
        System.out.println("Total: " + tasks.size() + " task(s)");
        System.out.println();
    }

    // ─── Table formatting helpers ───────────────────────────────

    /**
     * Repeats a string n times (Java 8 compatible).
     */
//    private static String repeat(String str, int count) {
//        StringBuilder sb = new StringBuilder();
//        for (int i = 0; i < count; i++) {
//            sb.append(str);
//        }
//        return sb.toString();
//    }




    //  3. Mark Task as Done
    public void markTaskDone(int id) {

        Task tomarkdone =tasks.stream().filter(t-> t.getId() == id).findFirst().orElse(null);
        if (tomarkdone != null) {
                if (tomarkdone.isCompleted()) {
                    System.out.println(">> Task [" + id + "] is already marked as Done.");
                } else {
                    tasks.remove(tomarkdone);
                    tomarkdone.setCompleted(true);
                    tasks.add(tomarkdone);
                    System.out.println(">> Task marked as done: " + tomarkdone);
                }
                return;
        }

        System.out.println(">> ERROR: Task with ID " + id + " not found.");
    }

    // 4. Delete Task

    public void deleteTask(int id) {
        Task removed =tasks.stream().filter(t-> t.getId() == id).findFirst().orElse(null);
        if (removed != null) {
            tasks.remove(removed);
            System.out.println(">> Task deleted: " + removed);
            return;
        }
        System.out.println(">> ERROR: Task with ID " + id + " not found.");
    }

    //  Providing value for Priority
    private static int priorityWeight(Task task) {
        String priority = task.getPriority();
        if ("High".equals(priority)) {
            return 1;
        } else if ("Medium".equals(priority)) {
            return 2;
        } else  {
            return 3;
        }
    }

    // To set new ID
    private void recalculateNextId() {
        int maxId = 0;
        for (Task task : tasks) {
            if (task.getId() > maxId) {
                maxId = task.getId();
            }
        }
        this.nextId = maxId + 1;
    }
}
