package com.umang.taskflow.pattern.observer;

import com.umang.taskflow.model.Task;

public interface TaskObserver {

    void update(String event, Task task);

}