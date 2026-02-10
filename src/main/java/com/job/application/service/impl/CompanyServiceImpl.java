package com.job.application.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.job.application.DTO.CompanyDTO;
import com.job.application.entity.Company;
import com.job.application.exceptionhandle.ResourceNotFoundException;
import com.job.application.repository.CompanyRepository;
import com.job.application.service.CompanyService;

@Service
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final ModelMapper modelMapper;

    // Constructor Injection (Best Practice)
    public CompanyServiceImpl(CompanyRepository companyRepository,
                              ModelMapper modelMapper) {
        this.companyRepository = companyRepository;
        this.modelMapper = modelMapper;
    }

    // ================= GET ALL COMPANIES =================
    @Override
    public List<CompanyDTO> getAllCompanies() {
        List<Company> companies = companyRepository.findAll();

        return companies.stream()
                .map(company -> modelMapper.map(company, CompanyDTO.class))
                .collect(Collectors.toList());
    }

    // ================= GET COMPANY BY ID =================
    @Override
    public CompanyDTO getCompanyById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id : " + id));

        return modelMapper.map(company, CompanyDTO.class);
    }

    // ================= CREATE COMPANY =================
    @Override
    public CompanyDTO createCompany(CompanyDTO dto) {
        Company company = modelMapper.map(dto, Company.class);
        Company savedCompany = companyRepository.save(company);
        return modelMapper.map(savedCompany, CompanyDTO.class);
    }

    // ================= UPDATE COMPANY =================
    @Override
    public CompanyDTO updateCompany(Long id, CompanyDTO dto) {
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id : " + id));

        existingCompany.setName(dto.getName());
        existingCompany.setDescription(dto.getDescription());

        Company updatedCompany = companyRepository.save(existingCompany);
        return modelMapper.map(updatedCompany, CompanyDTO.class);
    }

    // ================= DELETE COMPANY =================
    @Override
    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Company not found with id : " + id));

        companyRepository.delete(company);
    }
}
