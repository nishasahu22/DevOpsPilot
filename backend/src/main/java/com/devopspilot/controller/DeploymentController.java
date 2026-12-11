package com.devopspilot.controller;

import com.devopspilot.dto.DeploymentRequest;
import com.devopspilot.model.Deployment;
import com.devopspilot.repository.DeploymentRepository;
import com.devopspilot.repository.ProjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/deployments")
@CrossOrigin(origins = "http://localhost:5173")
public class DeploymentController {
    private final DeploymentRepository deployments;
    private final ProjectRepository projects;
    public DeploymentController(DeploymentRepository deployments, ProjectRepository projects) {
        this.deployments = deployments; this.projects = projects;
    }
    @GetMapping public List<Deployment> all() { return deployments.findAll(); }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Deployment create(@Valid @RequestBody DeploymentRequest request) {
        var project = projects.findById(request.projectId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
        return deployments.save(new Deployment(project.getId(), project.getName(), request.environment(),
            request.version(), "SUCCESS"));
    }
}
