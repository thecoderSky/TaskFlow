package com.umang.taskflow.pattern.strategy;

import com.umang.taskflow.model.Task;

import java.util.Comparator;
import java.util.List;

public class DueDateSortStrategy implements TaskSortStrategy{

    @Override
    public List<Task> sort(List<Task> tasks){

        tasks.sort(
                Comparator.comparing(Task::getDueDate)
        );

        return tasks;

    }

}