package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.*;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAccessService {

    private final UserAccessRepository userAccessRepository;
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final DepotRepository depotRepository;
    private final AccountingYearRepository accountingYearRepository;

    public UserAccessService(UserAccessRepository userAccessRepository,
                              UserRepository userRepository,
                              CompanyRepository companyRepository,
                              DepotRepository depotRepository,
                              AccountingYearRepository accountingYearRepository) {
        this.userAccessRepository = userAccessRepository;
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
        this.depotRepository = depotRepository;
        this.accountingYearRepository = accountingYearRepository;
    }

    public UserAccess assignAccess(Long userId, Long companyId, Long depotId, Long accountingYearId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        Depot depot = depotRepository.findById(depotId)
                .orElseThrow(() -> new ResourceNotFoundException("Depot not found"));
        AccountingYear accountingYear = accountingYearRepository.findById(accountingYearId)
                .orElseThrow(() -> new ResourceNotFoundException("Accounting year not found"));

        UserAccess access = new UserAccess();
        access.setUser(user);
        access.setCompany(company);
        access.setDepot(depot);
        access.setAccountingYear(accountingYear);
        return userAccessRepository.save(access);
    }

    public List<UserAccess> getAccessForUsername(String username) {
        return userAccessRepository.findByUserUsername(username);
    }

    public List<UserAccess> getAllAccess() {
        return userAccessRepository.findAll();
    }

    public void deleteAccess(Long id) {
        if (!userAccessRepository.existsById(id)) {
            throw new ResourceNotFoundException("Access assignment not found");
        }
        userAccessRepository.deleteById(id);
    }
}