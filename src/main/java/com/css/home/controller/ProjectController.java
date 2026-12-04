package com.css.home.controller;

import java.security.Principal;
import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.css.home.entity.Project;
import com.css.home.service.ProjectService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public List<Project> list(Principal principal) {
        return projectService.getMyProjects(principal.getName());
    }

    @PostMapping
    public Project create(@RequestBody Project project, Principal principal) {
        return projectService.createProject(project, principal.getName());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id, Principal principal) {
        projectService.deleteProject(id, principal.getName());
    }
}
