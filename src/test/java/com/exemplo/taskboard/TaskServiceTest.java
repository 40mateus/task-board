package com.exemplo.taskboard;

import com.exemplo.taskboard.service.TaskService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {

    @Test
    void criarEListar() {
        TaskService svc = new TaskService();
        svc.criarTarefa("T1","Desc");
        assertFalse(svc.listarTarefas().isEmpty());
    }
}
