package com.job.application.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.job.application.DTO.JobDTO;
import com.job.application.entity.Job;
import com.job.application.repository.JobRepository;
import com.job.application.service.JobService;

@Service
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final ModelMapper modelMapper;

    // Constructor Injection (Best Practice)
    public JobServiceImpl(JobRepository jobRepository, ModelMapper modelMapper) {
        this.jobRepository = jobRepository;
        this.modelMapper = modelMapper;
    }

    // ================= GET ALL JOBS =================
    @Override
    public List<JobDTO> getAllJobs() {
        List<Job> jobs = jobRepository.findAll();

        return jobs.stream()
                   .map(job -> modelMapper.map(job, JobDTO.class))
                   .collect(Collectors.toList());
    }

    // ================= GET JOB BY ID =================
    @Override
    public JobDTO getJobById(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id : " + id));

        return modelMapper.map(job, JobDTO.class);
    }

    // ================= CREATE JOB =================
    @Override
    public JobDTO createJob(JobDTO dto) {
        Job job = modelMapper.map(dto, Job.class);
        Job savedJob = jobRepository.save(job);
        return modelMapper.map(savedJob, JobDTO.class);
    }

    // ================= UPDATE JOB =================
    @Override
    public JobDTO updateJob(Long id, JobDTO dto) {
        Job existingJob = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id : " + id));

        // Update fields
        existingJob.setJobTitle(dto.getJobTitle());
        existingJob.setDescription(dto.getDescription());
        existingJob.setMinSalary(dto.getMinSalary());
        existingJob.setMaxSalary(dto.getMaxSalary());
        existingJob.setLocation(dto.getLocation());

        Job updatedJob = jobRepository.save(existingJob);
        return modelMapper.map(updatedJob, JobDTO.class);
    }

    // ================= DELETE JOB =================
    @Override
    public void deleteJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found with id : " + id));

        jobRepository.delete(job);
    }
}
