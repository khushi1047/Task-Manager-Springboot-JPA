package com.example.task_manager.console;

import com.example.task_manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class ConsoleApp implements CommandLineRunner {

    @Autowired
    private TaskService service;

    private void printMenu() {
        System.out.println("\n========== TASK MANAGER ==========");
        System.out.println("1. Add a task");
        System.out.println("2. Remove a task");
        System.out.println("3. List all tasks");
        System.out.println("4. Mark task completed");
        System.out.println("5. Edit task");
        System.out.println("6. Search tasks");
        System.out.println("7. List pending");
        System.out.println("8. List completed");
        System.out.println("9. Delete all");
        System.out.println("10. Exit");
        System.out.println();
        System.out.print("Choose: ");
    }

    @Override
    public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> { System.out.print("Title: "); service.addTask(sc.nextLine()); }
                case 2 -> { System.out.print("ID: "); System.out.println(service.deleteTask(sc.nextInt()) > 0 ? "Deleted" : "Not found"); }
                case 3 -> {
    var tasks = service.getAllTasks();
    if (tasks.isEmpty()) {
        System.out.println("No tasks found.");
    } else {
        tasks.forEach(t -> System.out.println(t.getId() + ". " + t.getTitle() + " - " + t.getStatus()));
    }
}
                case 4 -> { System.out.print("ID: "); System.out.println(service.markCompleted(sc.nextInt()) > 0 ? "Done" : "Not found"); }
                case 5 -> { System.out.print("ID: "); int id = sc.nextInt(); sc.nextLine(); System.out.print("New title: "); System.out.println(service.editTask(id, sc.nextLine()) > 0 ? "Updated" : "Not found"); }
                case 6 -> { System.out.print("Keyword: "); service.search(sc.nextLine()).forEach(t -> System.out.println(t.getId() + ". " + t.getTitle())); }
                case 7 -> {
    var pending = service.getByStatus("Pending");
    if (pending.isEmpty()) {
        System.out.println("No pending tasks.");
    } else {
        pending.forEach(t -> System.out.println(t.getId() + ". " + t.getTitle()));
    }
}

case 8 -> {
    var completed = service.getByStatus("Completed");
    if (completed.isEmpty()) {
        System.out.println("No completed tasks.");
    } else {
        completed.forEach(t -> System.out.println(t.getId() + ". " + t.getTitle()));
    }
}
                case 9 -> System.out.println(service.deleteAll() + " tasks deleted.");
                case 10 -> { System.out.println("Exiting Task Manager... Have a productive day!"); return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
}