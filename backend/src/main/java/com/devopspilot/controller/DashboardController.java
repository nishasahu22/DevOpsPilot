package com.devopspilot.controller;

import com.devopspilot.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardController {
    private final ProjectRepository projects;
    private final PipelineRunRepository pipelines;
    private final DeploymentRepository deployments;
    public DashboardController(ProjectRepository projects, PipelineRunRepository pipelines, DeploymentRepository deployments) {
        this.projects = projects; this.pipelines = pipelines; this.deployments = deployments;
    }
    @GetMapping public Map<String, Object> metrics() {
        var allRuns = pipelines.findAll();
        long successful = allRuns.stream().filter(r -> "SUCCESS".equals(r.getStatus())).count();
        long failed = allRuns.size() - successful;
        return Map.of("totalProjects", projects.count(), "totalPipelines", allRuns.size(),
            "successfulPipelines", successful, "failedPipelines", failed, "totalDeployments", deployments.count(),
            "recentPipelines", pipelines.findTop10ByOrderByStartedAtDesc(),
            "recentDeployments", deployments.findTop10ByOrderByDeployedAtDesc());
    }
}
