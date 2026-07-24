package com.umang.taskflow.model;

import com.umang.taskflow.enums.Priority;
import com.umang.taskflow.enums.RecurrenceType;
import com.umang.taskflow.enums.TaskStatus;

import java.time.LocalDateTime;

public class Task {

    private int id;
    private String title;
    private String description;
    private Priority priority;
    private TaskStatus status;
    private RecurrenceType recurrenceType;
    private LocalDateTime dueDate;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
    private int estimatedMinutes;
    private int actualMinutes;
    private int categoryId;
    private int userId;

    public Task() {
    }

    public Task(int id,
                String title,
                String description,
                Priority priority,
                TaskStatus status,
                RecurrenceType recurrenceType,
                LocalDateTime dueDate,
                LocalDateTime createdAt,
                LocalDateTime completedAt,
                int estimatedMinutes,
                int actualMinutes,
                int categoryId,
                int userId) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.recurrenceType = recurrenceType;
        this.dueDate = dueDate;
        this.createdAt = createdAt;
        this.completedAt = completedAt;
        this.estimatedMinutes = estimatedMinutes;
        this.actualMinutes = actualMinutes;
        this.categoryId = categoryId;
        this.userId = userId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public RecurrenceType getRecurrenceType() {
        return recurrenceType;
    }

    public void setRecurrenceType(RecurrenceType recurrenceType) {
        this.recurrenceType = recurrenceType;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public void setEstimatedMinutes(int estimatedMinutes) {
        this.estimatedMinutes = estimatedMinutes;
    }

    public int getActualMinutes() {
        return actualMinutes;
    }

    public void setActualMinutes(int actualMinutes) {
        this.actualMinutes = actualMinutes;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", priority=" + priority +
                ", status=" + status +
                ", recurrenceType=" + recurrenceType +
                ", dueDate=" + dueDate +
                ", createdAt=" + createdAt +
                ", completedAt=" + completedAt +
                ", estimatedMinutes=" + estimatedMinutes +
                ", actualMinutes=" + actualMinutes +
                ", categoryId=" + categoryId +
                ", userId=" + userId +
                '}';
    }
}