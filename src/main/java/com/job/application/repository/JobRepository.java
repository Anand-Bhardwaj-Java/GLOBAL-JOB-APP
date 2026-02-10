package com.job.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.application.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long>{

}
