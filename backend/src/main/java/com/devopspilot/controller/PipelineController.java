package com.devopspilot.controller;

import com.devopspilot.model.PipelineRun;
import com.devopspilot.repository.ProjectRepository;
import com.devopspilot.repository.PipelineRunRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@RestController
@RequestMapping("/api/pipelines")
@CrossOrigin(origins = "http://localhost:5173")
public class PipelineController {
    private final PipelineRunRepository runs;
    private final ProjectRepository projects;
    public PipelineController(PipelineRunRepository runs, ProjectRepository projects) { this.runs = runs; this.projects = projects; }

    @GetMapping public List<PipelineRun> all() { return runs.findAll(); }

    @PostMapping("/trigger/{projectId}")
    @ResponseStatus(HttpStatus.CREATED)
    public PipelineRun trigger(@PathVariable Long projectId) {
        var project = projects.findById(projectId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
        // Demo simulation only: this does not execute the repository's actual build.
        boolean passed = ThreadLocalRandom.current().nextInt(100) < 85;
        return runs.save(new PipelineRun(project.getId(), project.getName(), passed ? "SUCCESS" : "FAILED",
            "Manual demo run", ThreadLocalRandom.current().nextInt(8, 46)));
    }
}
