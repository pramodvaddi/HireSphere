package com.pramodvaddiraju.HireSphere.service;

import com.pramodvaddiraju.HireSphere.entity.Job;
import com.pramodvaddiraju.HireSphere.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class JobServiceImpl implements JobService{

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    @Override
    public Job getJobById(Long id) {
        return jobRepository.findById(id).orElseThrow(()-> new RuntimeException("Job id not found"));
    }

    @Override
    public Job updateJob(Long id, Job jobDetails) {
        Job existing = getJobById(id);
        existing.setTitle(jobDetails.getTitle());
        existing.setCompany(jobDetails.getCompany());
        existing.setLocation(jobDetails.getLocation());
        existing.setDescription(jobDetails.getDescription());
        return jobRepository.save(existing);
    }

    @Override
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
}
