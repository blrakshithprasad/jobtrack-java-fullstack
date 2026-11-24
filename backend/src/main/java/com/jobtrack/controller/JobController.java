package com.jobtrack.controller;
import com.jobtrack.dto.JobDtos.*;import com.jobtrack.service.JobService;import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.List;
@RestController @RequestMapping("/api") public class JobController {
 private final JobService service;public JobController(JobService s){service=s;}
 @GetMapping("/applications") public List<JobResponse> list(Authentication a){return service.list(a.getName());}
 @PostMapping("/applications") public JobResponse create(Authentication a,@Valid @RequestBody JobRequest r){return service.create(a.getName(),r);}
 @PutMapping("/applications/{id}") public JobResponse update(Authentication a,@PathVariable Long id,@Valid @RequestBody JobRequest r){return service.update(a.getName(),id,r);}
 @DeleteMapping("/applications/{id}") public void delete(Authentication a,@PathVariable Long id){service.delete(a.getName(),id);}
 @GetMapping("/dashboard") public DashboardResponse dashboard(Authentication a){return service.dashboard(a.getName());}
}
