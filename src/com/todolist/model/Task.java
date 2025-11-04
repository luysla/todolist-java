package com.todolist.model;

import java.time.LocalDate;

public class Task {
    private static int countId = 0;
    private final int id;
    private String title;
    private String description;
    private LocalDate dueDate;
    private TypeStatus status;

    public Task(String title, String description, LocalDate dueDate) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.status = TypeStatus.PENDENTE;
        this.id = ++countId;
    }

    public TypeStatus getStatus() {
        return status;
    }

    public void setStatus(TypeStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return """
                ---------------------------------
                | === Tarefa ===
                | ID: %d
                | Título: %s
                | Descrição: %s
                | Data de Entrega: %s
                | Status: %s
                ---------------------------------
        """.formatted(this.id, this.title, this.description, this.dueDate, this.status);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public int getId() {
        return id;
    }
}
