package com.umang.taskflow.pattern.observer;

import com.umang.taskflow.model.Task;

public class NotificationObserver implements TaskObserver {

    @Override
    public void update(String event, Task task) {

        System.out.println("\n========== NOTIFICATION ==========");
        System.out.println(event + " : " + task.getTitle());
        System.out.println("==================================");

    }
}