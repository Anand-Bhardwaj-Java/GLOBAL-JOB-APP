package com.job.application.service;

import java.util.List;

import com.job.application.DTO.JobDTO;

public interface JobService {
	public List<JobDTO>getAllJobs();
	 JobDTO getJobById(Long id);
	 JobDTO createJob(JobDTO dto);
	 JobDTO updateJob(Long id,JobDTO dto);
	 void deleteJob(Long id);
}
