package com.pramodvaddiraju.HireSphere.service;

import com.pramodvaddiraju.HireSphere.entity.Job;
import com.pramodvaddiraju.HireSphere.repository.JobRepository;

import java.util.List;

public interface JobService {
    Job createJob(Job job);
    List<Job> getAllJobs();
    Job getJobById(Long id);
    Job updateJob(Long id, Job job);
    void deleteJob(Long id);

}
