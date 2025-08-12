package com.exemplo.taskboard.model;

import java.util.UUID;

public class Task {
    private String id;
    private String titulo;
    private String descricao;
    private String status; // TODO, IN_PROGRESS, DONE

    public Task(String titulo, String descricao) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.descricao = descricao;
        this.status = "TODO";
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %s", status, titulo, id, descricao);
    }
}
