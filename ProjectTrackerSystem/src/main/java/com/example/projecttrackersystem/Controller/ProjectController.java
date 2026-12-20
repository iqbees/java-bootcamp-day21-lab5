package com.example.projecttrackersystem.Controller;

import com.example.projecttrackersystem.Api.ApiResponse;
import com.example.projecttrackersystem.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    private final List<Project> projects = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody Project project) {
        for (Project p : projects) {
            if (p.getId().equals(project.getId())) {
                return new ApiResponse("Project with that id already exists");
            }
        }

        projects.add(project);
        return new ApiResponse("Project added successfully");
    }

    @GetMapping("/get")
    public List<Project> getProjects() {
        return projects;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateProject(@PathVariable String id, @RequestBody Project project) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                project.setId(id);
                projects.set(i, project);
                return new ApiResponse("Project updated successfully");
            }
        }

        return new ApiResponse("Project with that id not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteProject(@PathVariable String id) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId().equals(id)) {
                projects.remove(i);
                return new ApiResponse("Project deleted successfully");
            }
        }

        return new ApiResponse("Project with that id not found");
    }

    @PutMapping("/update-status/{id}/{status}")
    public ApiResponse updateStatus(@PathVariable String id, @PathVariable boolean status) {
        for (Project project : projects) {
            if (project.getId().equals(id)) {
                project.setStatus(status);
                return new ApiResponse("Project status updated successfully");
            }
        }

        return new ApiResponse("Project with that id not found");
    }

    @GetMapping("/get-by-title/{title}")
    public Project getProjectByTitle(@PathVariable String title) {
        for (Project project : projects) {
            if (project.getTitle().equalsIgnoreCase(title)) {
                return project;
            }
        }
        return null;
    }

    @GetMapping("/get-by-company/{companyName}")
    public List<Project> getProjectsByCompany(@PathVariable String companyName) {
        List<Project> list = new ArrayList<>();
        for (Project project : projects) {
            if (project.getCompanyName().equalsIgnoreCase(companyName)) {
                list.add(project);
            }
        }
        return list;
    }
}