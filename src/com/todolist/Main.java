package com.todolist;

import com.todolist.model.Task;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);
        int optionNumber;

        do {
            System.out.println("==== Meu ToDoList ====");
            System.out.println("Digite as opções disponíveis abaixo:");
            System.out.println("1 - Criar um novo tarefa :)");
            System.out.println("2 - Listar tarefas pendentes");
            System.out.println("3 - Buscar tarefa pelo título");
            System.out.println("4 - Marcar tarefa como concluída :D");
            System.out.println("5 - Exluir tarefa");
            System.out.println("0 - Sair");
            System.out.println();

            optionNumber = Integer.parseInt(sc.nextLine());
            switch (optionNumber) {
                case 1 -> {
                    System.out.println("Vamos cadastrar uma nova tarefa!");
                    System.out.print("Digite o título da tarefa: ");
                    String title = sc.nextLine();
                    System.out.print("Digite a descrição: ");
                    String description = sc.nextLine();
                    LocalDate formatedDueDate = null;

                    while (formatedDueDate == null) {
                        System.out.print("Digite a data para finalizar a tarefa - (formato válido: DD/MM/AAAA): ");
                        String dueDate = sc.nextLine();
                        try {
                            formatedDueDate = LocalDate.parse(dueDate, FORMATTER);
                        } catch (DateTimeParseException e) {
                            System.out.println(">>> ERRO: Formato de data inválido. Tente novamente.");
                        }
                    }

                    Task newTask = new Task(title, description, formatedDueDate);
                    System.out.println(newTask);
                }
            }
        } while(optionNumber != 0);

        sc.close();
    }
}
