package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.Company;
import com.dptechcodes.erp.exception.ResourceAlreadyExistsException;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Company saveCompany(Company company) {
        if (companyRepository.existsByCompanyName(company.getCompanyName())) {
            throw new ResourceAlreadyExistsException("Company already exists");
        }
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompanyById(Long id) {
        return companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
    }

    public Company updateCompany(Long id, Company company) {
        Company existing = getCompanyById(id);
        existing.setCompanyName(company.getCompanyName());
        existing.setDescription(company.getDescription());
        existing.setActive(company.getActive());
        return companyRepository.save(existing);
    }

    public void deleteCompany(Long id) {
        if (!companyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Company not found");
        }
        companyRepository.deleteById(id);
    }
}