package com.jobtrack.dto;
import com.jobtrack.entity.JobApplication;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
public class JobDtos {
 public record JobRequest(@NotBlank @Size(max=140) String company, @NotBlank @Size(max=140) String role,
   @Size(max=500) String jobUrl, JobApplication.Status status, @Size(max=80) String location,
   @Size(max=1000) String notes, LocalDate appliedDate, LocalDate followUpDate) {}
 public record JobResponse(Long id,String company,String role,String jobUrl,JobApplication.Status status,String location,String notes,LocalDate appliedDate,LocalDate followUpDate,LocalDateTime createdAt) {
  public static JobResponse from(JobApplication j){return new JobResponse(j.getId(),j.getCompany(),j.getRole(),j.getJobUrl(),j.getStatus(),j.getLocation(),j.getNotes(),j.getAppliedDate(),j.getFollowUpDate(),j.getCreatedAt());}
 }
 public record DashboardResponse(long total,long applied,long interviews,long offers,long rejected) {}
}
