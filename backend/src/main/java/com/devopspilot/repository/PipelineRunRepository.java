package com.devopspilot.repository;
import com.devopspilot.model.PipelineRun;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PipelineRunRepository extends JpaRepository<PipelineRun, Long> {
    List<PipelineRun> findTop10ByOrderByStartedAtDesc();
}
