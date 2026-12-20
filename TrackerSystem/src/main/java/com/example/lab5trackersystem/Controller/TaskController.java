package com.example.lab5trackersystem.Controller;

import com.example.lab5trackersystem.Api.ApiResponse;
import com.example.lab5trackersystem.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task) {
        for (Task t : tasks) {
            if (t.getId().equals(task.getId())) {
                return new ApiResponse("Task with that id already exists");
            }
        }

        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    @GetMapping("/get")
    public List<Task> getTasks() {
        return tasks;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable String id, @RequestBody Task task) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                task.setId(id);
                tasks.set(i, task);
                return new ApiResponse("Task updated successfully");
            }
        }

        return new ApiResponse("Task with that id not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteTask(@PathVariable String id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId().equals(id)) {
                tasks.remove(i);
                return new ApiResponse("Task deleted successfully");
            }
        }

        return new ApiResponse("Task with that id not found");
    }

    @PutMapping("/update-status/{id}/{status}")
    public ApiResponse updateStatus(@PathVariable String id, @PathVariable boolean status) {
        for (Task task : tasks) {
            if (task.getId().equals(id)) {
                task.setStatus(status);
                return new ApiResponse("Task status updated successfully");
            }
        }

        return new ApiResponse("Task with that id not found");
    }

    @GetMapping("/get-by-title/{title}")
    public Task getTaskByTitle(@PathVariable String title) {
        for (Task task : tasks) {
            if (task.getTitle().equalsIgnoreCase(title)) {
                return task;
            }
        }
        return null;
    }

    @GetMapping("/get-by-company/{companyName}")
    public List<Task> getTasksByCompany(@PathVariable String companyName) {
        List<Task> list = new ArrayList<>();
        for (Task task : tasks) {
            if (task.getCompanyName().equalsIgnoreCase(companyName)) {
                list.add(task);
            }
        }
        return list;
    }
}