package com.umang.taskflow.controller;

import com.umang.taskflow.model.Task;
import com.umang.taskflow.service.TaskService;

import java.util.List;

public class TaskController {

    private final TaskService service = new TaskService();

    public boolean createTask(Task task) {
        return service.createTask(task);
    }

    public List<Task> getAllTasks() {
        return service.getAllTasks();
    }

    public boolean updateTaskStatus(int taskId, String status) {
        return service.updateTaskStatus(taskId, status);
    }


    public boolean deleteTask(int taskId) {
        return service.deleteTask(taskId);
    }

    public int getTotalTasks() {
        return service.getTotalTasks();
    }

    public int getCompletedTasks() {
        return service.getCompletedTasks();
    }

    public int getPendingTasks() {
        return service.getPendingTasks();
    }

    public int getHighPriorityTasks() {
        return service.getHighPriorityTasks();
    }

    public List<Task> searchByStatus(String status){
        return service.searchByStatus(status);
    }
}