package com.devopspilot.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public record ProjectRequest(
    @NotBlank @Size(max=100) String name,
    @Size(max=500) String repositoryUrl,
    @Size(max=1000) String description,
    @NotBlank String environment
) {}
