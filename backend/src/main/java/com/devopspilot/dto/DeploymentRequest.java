package com.devopspilot.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
public record DeploymentRequest(
    @NotNull Long projectId,
    @NotBlank String environment,
    @NotBlank @Size(max=40) String version
) {}
