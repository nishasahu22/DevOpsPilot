package com.devopspilot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "deployments")
public class Deployment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long projectId;
    private String projectName;
    private String environment;
    private String version;
    private String status;
    private LocalDateTime deployedAt;

    public Deployment() {}
    public Deployment(Long projectId, String projectName, String environment, String version, String status) {
        this.projectId = projectId; this.projectName = projectName; this.environment = environment;
        this.version = version; this.status = status; this.deployedAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Long getProjectId() { return projectId; }
    public String getProjectName() { return projectName; }
    public String getEnvironment() { return environment; }
    public String getVersion() { return version; }
    public String getStatus() { return status; }
    public LocalDateTime getDeployedAt() { return deployedAt; }
}
