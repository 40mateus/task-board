package com.exemplo.taskboard.dao;

import com.exemplo.taskboard.model.Task;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    private final List<Task> tasks = new ArrayList<>();

    public void adicionar(Task task) {
        tasks.add(task);
    }

    public List<Task> listar() {
        return new ArrayList<>(tasks);
    }

    public Task buscarPorId(String id) {
        return tasks.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null);
    }
}
