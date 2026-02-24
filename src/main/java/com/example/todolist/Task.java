package com.example.todolist;

public class Task {
    private int id;
    private String title;
    private String description;
    private String category;
    private String status;

    public Task(int id, String title, String description, String category, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setCategory(String category) { this.category = category; }
    public void setStatus(String status) { this.status = status; }
}

