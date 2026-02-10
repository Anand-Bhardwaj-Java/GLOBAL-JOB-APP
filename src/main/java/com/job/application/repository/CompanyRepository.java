package com.job.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.job.application.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long>{

}
