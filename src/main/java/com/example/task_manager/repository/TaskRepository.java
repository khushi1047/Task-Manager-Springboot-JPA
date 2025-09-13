package com.example.task_manager.repository;

import com.example.task_manager.model.Task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class TaskRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Task mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Task(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("status")
        );
    }

    public void addTask(String title) {
        jdbcTemplate.update("INSERT INTO tasks (title) VALUES (?)", title);
    }

    public int deleteTask(int id) {
        return jdbcTemplate.update("DELETE FROM tasks WHERE id = ?", id);
    }

    public List<Task> findAll() {
        return jdbcTemplate.query("SELECT * FROM tasks", this::mapRow);
    }

    public int markCompleted(int id) {
        return jdbcTemplate.update("UPDATE tasks SET status = 'Completed' WHERE id = ?", id);
    }

    public int updateTask(int id, String title) {
        return jdbcTemplate.update("UPDATE tasks SET title = ? WHERE id = ?", title, id);
    }

    public List<Task> searchTasks(String keyword) {
        return jdbcTemplate.query("SELECT * FROM tasks WHERE title LIKE ?", this::mapRow, "%" + keyword + "%");
    }

    public List<Task> findByStatus(String status) {
        return jdbcTemplate.query("SELECT * FROM tasks WHERE status = ?", this::mapRow, status);
    }

    public int deleteAll() {
         int rowsDeleted = jdbcTemplate.update("DELETE FROM tasks");
    jdbcTemplate.execute("ALTER TABLE tasks AUTO_INCREMENT = 1");
    return rowsDeleted;
    }
}
