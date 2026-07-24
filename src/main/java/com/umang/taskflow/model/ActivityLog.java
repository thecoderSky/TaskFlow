package com.umang.taskflow.model;

import java.time.LocalDateTime;

public class ActivityLog {

    private int id;
    private String action;
    private LocalDateTime createdAt;

    public ActivityLog() {
    }

    public ActivityLog(int id, String action, LocalDateTime createdAt) {
        this.id = id;
        this.action = action;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}