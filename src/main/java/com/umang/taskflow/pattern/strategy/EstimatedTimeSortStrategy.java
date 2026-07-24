package com.umang.taskflow.pattern.strategy;

import com.umang.taskflow.model.Task;

import java.util.Comparator;
import java.util.List;

public class EstimatedTimeSortStrategy implements TaskSortStrategy {

    @Override
    public List<Task> sort(List<Task> tasks) {

        tasks.sort(
                Comparator.comparingInt(Task::getEstimatedMinutes)
        );

        return tasks;
    }
}