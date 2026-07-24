package com.umang.taskflow.pattern.strategy;

import com.umang.taskflow.model.Task;
import java.util.List;

public interface TaskSortStrategy {

    List<Task> sort(List<Task> tasks);

}