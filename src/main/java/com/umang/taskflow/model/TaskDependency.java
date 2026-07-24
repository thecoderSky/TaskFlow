package com.umang.taskflow.model;

public class TaskDependency {

    private int id;
    private int taskId;
    private int dependsOnTaskId;

    public TaskDependency() {
    }

    public TaskDependency(int id, int taskId, int dependsOnTaskId) {
        this.id = id;
        this.taskId = taskId;
        this.dependsOnTaskId = dependsOnTaskId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTaskId() {
        return taskId;
    }

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public int getDependsOnTaskId() {
        return dependsOnTaskId;
    }

    public void setDependsOnTaskId(int dependsOnTaskId) {
        this.dependsOnTaskId = dependsOnTaskId;
    }
}