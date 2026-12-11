package com.devopspilot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pipeline_runs")
public class PipelineRun {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long projectId;
    private String projectName;
    private String status;
    private String commitMessage;
    private Integer durationSeconds;
    private LocalDateTime startedAt;

    public PipelineRun() {}
    public PipelineRun(Long projectId, String projectName, String status, String commitMessage, Integer durationSeconds) {
        this.projectId = projectId; this.projectName = projectName; this.status = status;
        this.commitMessage = commitMessage; this.durationSeconds = durationSeconds; this.startedAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Long getProjectId() { return projectId; }
    public String getProjectName() { return projectName; }
    public String getStatus() { return status; }
    public String getCommitMessage() { return commitMessage; }
    public Integer getDurationSeconds() { return durationSeconds; }
    public LocalDateTime getStartedAt() { return startedAt; }
}
