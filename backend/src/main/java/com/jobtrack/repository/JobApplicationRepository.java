package com.jobtrack.repository;
import com.jobtrack.entity.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface JobApplicationRepository extends JpaRepository<JobApplication,Long> {
 List<JobApplication> findAllByUserIdOrderByCreatedAtDesc(Long userId);
 java.util.Optional<JobApplication> findByIdAndUserId(Long id, Long userId);
 long countByUserId(Long userId);
 long countByUserIdAndStatus(Long userId, JobApplication.Status status);
}
