package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.AccountingYear;
import com.dptechcodes.erp.entity.Company;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.AccountingYearRepository;
import com.dptechcodes.erp.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountingYearService {

    private final AccountingYearRepository accountingYearRepository;
    private final CompanyRepository companyRepository;

    public AccountingYearService(AccountingYearRepository accountingYearRepository, CompanyRepository companyRepository) {
        this.accountingYearRepository = accountingYearRepository;
        this.companyRepository = companyRepository;
    }

    public AccountingYear saveAccountingYear(Long companyId, AccountingYear accountingYear) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        accountingYear.setCompany(company);
        return accountingYearRepository.save(accountingYear);
    }

    public List<AccountingYear> getAllAccountingYears() {
        return accountingYearRepository.findAll();
    }

    public List<AccountingYear> getAccountingYearsByCompany(Long companyId) {
        return accountingYearRepository.findByCompanyId(companyId);
    }

    public AccountingYear getAccountingYearById(Long id) {
        return accountingYearRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accounting year not found"));
    }

    public void deleteAccountingYear(Long id) {
        if (!accountingYearRepository.existsById(id)) {
            throw new ResourceNotFoundException("Accounting year not found");
        }
        accountingYearRepository.deleteById(id);
    }
}