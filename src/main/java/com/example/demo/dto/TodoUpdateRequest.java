package com.example.demo.dto;

public class TodoUpdateRequest {
    private String title;
    private String description;
    private boolean isDone;

    public TodoUpdateRequest() {}

    public TodoUpdateRequest(String title, String description, boolean isDone) {
        this.title = title;
        this.description = description;
        this.isDone = isDone;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public boolean isDone() { return isDone; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setDone(boolean done) { isDone = done; }
}
