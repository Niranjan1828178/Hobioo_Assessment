package org.Spring;


public class Task {

    private int id;
    private String title;
    private String priority;   // "High", "Medium", or "Low"
    private boolean completed;


    public Task() {
    }


    public Task(int id, String title, String priority) {
        this.id = id;
        this.title = title;
        this.priority = priority;
        this.completed = false;
    }



    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPriority() {
        return priority;
    }

    public boolean isCompleted() {
        return completed;
    }



    public void setId(int id) {
        this.id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    //  Display
    @Override
    public String toString() {
        String status = completed ? "Done" : "Pending";
        return "[" + id + "] " + title + " | " + priority + " | " + status;
    }
}
