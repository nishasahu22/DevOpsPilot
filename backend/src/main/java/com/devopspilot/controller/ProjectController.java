package com.devopspilot.controller;

import com.devopspilot.dto.ProjectRequest;
import com.devopspilot.model.Project;
import com.devopspilot.repository.ProjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "http://localhost:5173")
public class ProjectController {
    private final ProjectRepository repository;
    public ProjectController(ProjectRepository repository) { this.repository = repository; }

    @GetMapping public List<Project> all() { return repository.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Project create(@Valid @RequestBody ProjectRequest request) {
        return repository.save(new Project(request.name(), request.repositoryUrl(), request.description(), request.environment()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        if (!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found");
        repository.deleteById(id);
    }
}
