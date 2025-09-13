package com.example.task_manager.service;

import com.example.task_manager.model.Task;
import com.example.task_manager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository repo;

    public void addTask(String title) { repo.addTask(title); }
    public int deleteTask(int id) { return repo.deleteTask(id); }
    public List<Task> getAllTasks() { return repo.findAll(); }
    public int markCompleted(int id) { return repo.markCompleted(id); }
    public int editTask(int id, String title) { return repo.updateTask(id, title); }
    public List<Task> search(String keyword) { return repo.searchTasks(keyword); }
    public List<Task> getByStatus(String status) { return repo.findByStatus(status); }
    public int deleteAll() { return repo.deleteAll(); }
}