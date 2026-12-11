package com.devopspilot.repository;
import com.devopspilot.model.Deployment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DeploymentRepository extends JpaRepository<Deployment, Long> {
    List<Deployment> findTop10ByOrderByDeployedAtDesc();
}
