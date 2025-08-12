package com.exemplo.taskboard.ui;

import com.exemplo.taskboard.service.TaskService;
import com.exemplo.taskboard.model.Task;

import java.util.List;
import java.util.Scanner;

public class BoardUI {
    private final TaskService service = new TaskService();
    private final Scanner sc = new Scanner(System.in);

    public void iniciar() {
        while (true) {
            System.out.println("\n--- BOARD DE TAREFAS ---");
            System.out.println("1. Criar tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Atualizar status");
            System.out.println("4. Visualizar por status");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;
            int op;
            try { op = Integer.parseInt(line); } catch (NumberFormatException e) { System.out.println("Entrada inválida"); continue; }

            switch (op) {
                case 1 -> criar();
                case 2 -> listar();
                case 3 -> atualizar();
                case 4 -> listarPorStatus();
                case 0 -> { System.out.println("Saindo..."); return; }
                default -> System.out.println("Opção inválida");
            }
        }
    }

    private void criar() {
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Descrição: ");
        String desc = sc.nextLine();
        service.criarTarefa(titulo, desc);
        System.out.println("Tarefa criada!");
    }

    private void listar() {
        List<Task> tasks = service.listarTarefas();
        if (tasks.isEmpty()) {
            System.out.println("Sem tarefas.");
            return;
        }
        tasks.forEach(System.out::println);
    }

    private void atualizar() {
        System.out.print("ID da tarefa: ");
        String id = sc.nextLine();
        System.out.print("Novo status (TODO/IN_PROGRESS/DONE): ");
        String status = sc.nextLine().trim().toUpperCase();
        if (status.isEmpty()) { System.out.println("Status inválido"); return; }
        if (service.atualizarStatus(id, status)) {
            System.out.println("Status atualizado!");
        } else {
            System.out.println("Tarefa não encontrada.");
        }
    }

    private void listarPorStatus() {
        System.out.print("Status (TODO/IN_PROGRESS/DONE): ");
        String status = sc.nextLine().trim().toUpperCase();
        List<Task> tasks = service.listarTarefas();
        tasks.stream().filter(t -> t.getStatus().equalsIgnoreCase(status)).forEach(System.out::println);
    }
}
