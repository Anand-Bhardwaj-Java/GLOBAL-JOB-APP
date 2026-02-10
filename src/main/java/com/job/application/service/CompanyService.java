package com.job.application.service;

import java.util.List;

import com.job.application.DTO.CompanyDTO;

public interface CompanyService {
	 List<CompanyDTO>getAllCompanies();
	
	CompanyDTO getCompanyById(Long id);
	
	CompanyDTO createCompany(CompanyDTO companyDTO);
	
	CompanyDTO updateCompany(Long id,CompanyDTO companyDTO);
	
	void deleteCompany(Long id);
	
}
