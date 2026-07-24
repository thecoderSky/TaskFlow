package com.umang.taskflow.pattern.command;

import com.umang.taskflow.controller.TaskController;

public class DeleteTaskCommand implements Command {

    private final TaskController controller;
    private final int taskId;

    public DeleteTaskCommand(TaskController controller, int taskId) {
        this.controller = controller;
        this.taskId = taskId;
    }

    @Override
    public void execute() {

        if (controller.deleteTask(taskId)) {
            System.out.println("✅ Task Deleted Successfully");
        } else {
            System.out.println("❌ Task Not Found");
        }

    }
}