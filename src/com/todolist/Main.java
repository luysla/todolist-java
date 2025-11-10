package com.todolist;

import com.todolist.model.Task;
import com.todolist.model.TypeStatus;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner sc = new Scanner(System.in);
        List<Task> tasks = new ArrayList<>();
        int optionNumber;

        do {
            System.out.println("==== Meu ToDoList ====");
            System.out.println("Digite as opções disponíveis abaixo:");
            System.out.println("1 - Criar um novo tarefa :)");
            System.out.println("2 - Listar tarefas pendentes");
            System.out.println("3 - Buscar tarefa pelo título");
            System.out.println("4 - Marcar tarefa como concluída :D");
            System.out.println("5 - Excluir tarefa");
            System.out.println("0 - Sair");
            System.out.println();

            optionNumber = Integer.parseInt(sc.nextLine());
            switch (optionNumber) {
                case 0 -> System.out.println("Saindooo... Até a próxima :D");
                case 1 -> {
                    System.out.println("Vamos cadastrar uma nova tarefa!");
                    String title = null;

                    while (title == null || title.trim().isEmpty()) {
                        System.out.println("Digite o título da tarefa: ");
                        title = sc.nextLine();

                        if(title.trim().isEmpty()) {
                            System.out.println("O título é obrigatório... Digite algo para continuar!");
                        }
                    }

                    System.out.println("Digite a descrição (opcional): ");
                    String description = sc.nextLine();
                    LocalDate formatedDueDate = null;

                    while (formatedDueDate == null) {
                        System.out.println("Digite a data para finalizar a tarefa - (formato válido: DD/MM/AAAA): ");
                        String dueDate = sc.nextLine();
                        try {
                            formatedDueDate = LocalDate.parse(dueDate, FORMATTER);
                        } catch (DateTimeParseException e) {
                            System.out.println(">>> ERRO: Formato de data inválido. Tente novamente.");
                        }
                    }

                    Task newTask = new Task(title, description, formatedDueDate);
                    tasks.add(newTask);
                    System.out.println(newTask);
                }
                case 2 -> {
                    System.out.println("Lista de tarefas pendentes:");
                    List<Task> results = tasks.stream().filter(task -> task.getStatus().equals(TypeStatus.PENDENTE)).toList();

                    if (results.isEmpty()) {
                        System.out.println("Não existe nenhuma tarefa pendente!");
                    } else {
                        results.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    System.out.println("Digite o título para buscar tarefa:");
                    String titleToSearch = sc.nextLine();

                    List<Task> results = tasks.stream().filter(task -> task.getTitle().toLowerCase().contains(titleToSearch.toLowerCase())).toList();

                    if (results.isEmpty()) {
                        System.out.println("Nenhuma tarefa com esse título encontrada!");
                    } else {
                        results.forEach(System.out::println);
                    }
                }
                case 4 -> {
                    System.out.println("Digite o id da tarefa que deseja concluir:");
                    int idTaskToClose = Integer.parseInt(sc.nextLine());

                    Optional<Task> taskToClose = tasks.stream().filter(task -> task.getId() == idTaskToClose).findFirst();
                    if(taskToClose.isEmpty()) {
                        System.out.println("Não existe tarefa com esse ID...Tente novamente!");
                    } else {
                        taskToClose.ifPresent(task -> task.setStatus(TypeStatus.CONCLUIDA));
                        System.out.println(taskToClose.get());
                    }
                }
                case 5 -> {
                    System.out.println("Digite o id da tarefa que deseja excluir:");
                    int idTaskToDelete = Integer.parseInt(sc.nextLine());

                    Optional<Task> taskToDelete = tasks.stream().filter(task -> task.getId() == idTaskToDelete).findFirst();
                    if(taskToDelete.isEmpty()) {
                        System.out.println("Não existe tarefa com esse ID...Tente novamente!");
                    } else {
                        taskToDelete.ifPresent(task -> task.setStatus(TypeStatus.CONCLUIDA));
                        tasks.remove(taskToDelete.get());
                        System.out.println("Tarefa excluída com sucesso!");
                    }
                }
                default -> System.out.println("Opção inválida... Digite novamente!");
            }
        } while(optionNumber != 0);

        sc.close();
    }
}
