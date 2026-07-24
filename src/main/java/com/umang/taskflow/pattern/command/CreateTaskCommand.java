package com.umang.taskflow.pattern.command;

import com.umang.taskflow.controller.TaskController;
import com.umang.taskflow.model.Task;

public class CreateTaskCommand implements Command {

    private final TaskController controller;
    private final Task task;

    public CreateTaskCommand(TaskController controller, Task task) {
        this.controller = controller;
        this.task = task;
    }

    @Override
    public void execute() {

        if (controller.createTask(task)) {
            System.out.println("✅ Task Created Successfully");
        } else {
            System.out.println("❌ Failed to Create Task");
        }

    }
}