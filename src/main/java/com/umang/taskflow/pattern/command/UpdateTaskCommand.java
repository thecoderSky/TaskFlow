package com.umang.taskflow.pattern.command;

import com.umang.taskflow.controller.TaskController;

public class UpdateTaskCommand implements Command {

    private final TaskController controller;
    private final int taskId;
    private final String status;

    public UpdateTaskCommand(TaskController controller, int taskId, String status) {
        this.controller = controller;
        this.taskId = taskId;
        this.status = status;
    }

    @Override
    public void execute() {

        if (controller.updateTaskStatus(taskId, status)) {
            System.out.println("✅ Task Updated");
        } else {
            System.out.println("❌ Update Failed");
        }

    }
}