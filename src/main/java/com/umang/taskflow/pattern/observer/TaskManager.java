package com.umang.taskflow.pattern.observer;

import com.umang.taskflow.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private final List<TaskObserver> observers = new ArrayList<>();

    public void addObserver(TaskObserver observer) {
        observers.add(observer);
    }

    public void notifyObservers(String event, Task task) {

        for (TaskObserver observer : observers) {
            observer.update(event, task);
        }

    }
}