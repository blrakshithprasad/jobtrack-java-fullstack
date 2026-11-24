package com.jobtrack.service;
import com.jobtrack.dto.JobDtos.*;import com.jobtrack.entity.*;import com.jobtrack.repository.*;
import org.springframework.stereotype.Service;import java.util.List;
@Service public class JobService {
 private final JobApplicationRepository jobs;private final UserRepository users;
 public JobService(JobApplicationRepository j,UserRepository u){jobs=j;users=u;}
 public List<JobResponse> list(String email){Long uid=user(email).getId();return jobs.findAllByUserIdOrderByCreatedAtDesc(uid).stream().map(JobResponse::from).toList();}
 public JobResponse create(String email,JobRequest r){JobApplication j=new JobApplication();apply(j,r);j.setUser(user(email));return JobResponse.from(jobs.save(j));}
 public JobResponse update(String email,Long id,JobRequest r){JobApplication j=owned(email,id);apply(j,r);return JobResponse.from(jobs.save(j));}
 public void delete(String email,Long id){jobs.delete(owned(email,id));}
 public DashboardResponse dashboard(String email){Long id=user(email).getId();return new DashboardResponse(jobs.countByUserId(id),jobs.countByUserIdAndStatus(id,JobApplication.Status.APPLIED),jobs.countByUserIdAndStatus(id,JobApplication.Status.INTERVIEW)+jobs.countByUserIdAndStatus(id,JobApplication.Status.ASSESSMENT),jobs.countByUserIdAndStatus(id,JobApplication.Status.OFFER),jobs.countByUserIdAndStatus(id,JobApplication.Status.REJECTED));}
 private User user(String email){return users.findByEmail(email).orElseThrow(()->new IllegalArgumentException("User not found"));}
 private JobApplication owned(String email,Long id){return jobs.findByIdAndUserId(id,user(email).getId()).orElseThrow(()->new IllegalArgumentException("Application not found"));}
 private void apply(JobApplication j,JobRequest r){j.setCompany(r.company().trim());j.setRole(r.role().trim());j.setJobUrl(r.jobUrl());j.setStatus(r.status()==null?JobApplication.Status.APPLIED:r.status());j.setLocation(r.location());j.setNotes(r.notes());j.setAppliedDate(r.appliedDate());j.setFollowUpDate(r.followUpDate());}
}
