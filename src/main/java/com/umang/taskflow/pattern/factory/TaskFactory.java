package com.umang.taskflow.pattern.factory;

import com.umang.taskflow.enums.Priority;
import com.umang.taskflow.enums.RecurrenceType;
import com.umang.taskflow.enums.TaskStatus;
import com.umang.taskflow.model.Task;

import java.time.LocalDateTime;

public class TaskFactory {

    public static Task createTask(
            String title,
            String description,
            Priority priority,
            int estimatedMinutes,
            int categoryId,
            int userId
    ){

        Task task = new Task();

        task.setTitle(title);
        task.setDescription(description);
        task.setPriority(priority);

        task.setStatus(TaskStatus.PENDING);
        task.setRecurrenceType(RecurrenceType.NONE);

        task.setDueDate(LocalDateTime.now().plusDays(1));

        task.setEstimatedMinutes(estimatedMinutes);
        task.setActualMinutes(0);

        task.setCategoryId(categoryId);
        task.setUserId(userId);

        return task;

    }

}