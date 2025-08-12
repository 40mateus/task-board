package com.exemplo.taskboard.service;

import com.exemplo.taskboard.dao.TaskDAO;
import com.exemplo.taskboard.model.Task;

import java.util.List;

public class TaskService {
    private final TaskDAO dao;

    public TaskService() {
        this.dao = new TaskDAO();
    }

    public void criarTarefa(String titulo, String descricao) {
        dao.adicionar(new Task(titulo, descricao));
    }

    public List<Task> listarTarefas() {
        return dao.listar();
    }

    public boolean atualizarStatus(String id, String novoStatus) {
        Task t = dao.buscarPorId(id);
        if (t != null) {
            t.setStatus(novoStatus);
            return true;
        }
        return false;
    }
}
