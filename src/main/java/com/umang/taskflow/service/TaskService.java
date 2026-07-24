package com.umang.taskflow.service;

import com.umang.taskflow.model.Task;
import com.umang.taskflow.repository.TaskRepository;

import java.util.List;

public class TaskService {

    private final TaskRepository repository = new TaskRepository();

    public boolean createTask(Task task) {
        return repository.createTask(task);
    }

    public List<Task> getAllTasks() {
        return repository.getAllTasks();
    }

    public boolean updateTaskStatus(int taskId, String status) {
        return repository.updateTaskStatus(taskId, status);
    }

    public boolean deleteTask(int taskId) {
        return repository.deleteTask(taskId);
    }

    public int getTotalTasks() {
        return repository.getTotalTasks();
    }

    public int getCompletedTasks() {
        return repository.getCompletedTasks();
    }

    public int getPendingTasks() {
        return repository.getPendingTasks();
    }

    public int getHighPriorityTasks() {
        return repository.getHighPriorityTasks();
    }

    public List<Task> searchByStatus(String status){
        return repository.searchByStatus(status);
    }
}