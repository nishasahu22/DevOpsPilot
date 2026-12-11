package com.devopspilot.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    private String repositoryUrl;
    @Column(length = 1000)
    private String description;
    private String environment;
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() { createdAt = LocalDateTime.now(); }

    public Project() {}
    public Project(String name, String repositoryUrl, String description, String environment) {
        this.name = name; this.repositoryUrl = repositoryUrl; this.description = description; this.environment = environment;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRepositoryUrl() { return repositoryUrl; }
    public void setRepositoryUrl(String repositoryUrl) { this.repositoryUrl = repositoryUrl; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
