package com.jobtrack.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="job_applications")
public class JobApplication {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false, length=140) private String company;
    @Column(nullable=false, length=140) private String role;
    @Column(length=500) private String jobUrl;
    @Enumerated(EnumType.STRING) @Column(nullable=false, length=30) private Status status = Status.APPLIED;
    @Column(length=80) private String location;
    @Column(length=1000) private String notes;
    private LocalDate appliedDate;
    private LocalDate followUpDate;
    @Column(nullable=false) private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(fetch=FetchType.LAZY, optional=false) @JoinColumn(name="user_id") private User user;
    public enum Status { SAVED, APPLIED, ASSESSMENT, INTERVIEW, OFFER, REJECTED, WITHDRAWN }
    public Long getId(){return id;} public String getCompany(){return company;} public void setCompany(String v){company=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;} public String getJobUrl(){return jobUrl;} public void setJobUrl(String v){jobUrl=v;}
    public Status getStatus(){return status;} public void setStatus(Status v){status=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;}
    public String getNotes(){return notes;} public void setNotes(String v){notes=v;} public LocalDate getAppliedDate(){return appliedDate;} public void setAppliedDate(LocalDate v){appliedDate=v;}
    public LocalDate getFollowUpDate(){return followUpDate;} public void setFollowUpDate(LocalDate v){followUpDate=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public User getUser(){return user;} public void setUser(User v){user=v;}
}
