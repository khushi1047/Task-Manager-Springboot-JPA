package com.example.task_manager.controller;

import com.example.task_manager.model.Task;
import com.example.task_manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService service;

    @GetMapping
    public List<Task> getAll() { return service.getAllTasks(); }

    @PostMapping
    public String add(@RequestParam String title) {
        service.addTask(title);
        return "Task added!";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteTask(id) > 0 ? "Deleted!" : "Not found!";
    }

    @PutMapping("/{id}/complete")
    public String complete(@PathVariable int id) {
        return service.markCompleted(id) > 0 ? "Marked as completed!" : "Not found!";
    }

    @PutMapping("/{id}")
    public String update(@PathVariable int id, @RequestParam String title) {
        return service.editTask(id, title) > 0 ? "Updated!" : "Not found!";
    }

    @GetMapping("/search")
    public List<Task> search(@RequestParam String keyword) {
        return service.search(keyword);
    }

    @GetMapping("/status/{status}")
    public List<Task> getByStatus(@PathVariable String status) {
        return service.getByStatus(status);
    }

    @DeleteMapping("/all")
    public String deleteAll() {
        int count = service.deleteAll();
        return count + " tasks deleted!";
    }
}