package com.umang.taskflow.pattern.strategy;

import com.umang.taskflow.model.Task;

import java.util.List;

public class SortContext {

    private TaskSortStrategy strategy;

    public SortContext(TaskSortStrategy strategy){
        this.strategy = strategy;
    }

    public List<Task> execute(List<Task> tasks){
        return strategy.sort(tasks);
    }

}