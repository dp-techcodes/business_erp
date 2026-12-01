package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.Depot;
import com.dptechcodes.erp.entity.Company;
import com.dptechcodes.erp.exception.ResourceAlreadyExistsException;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.DepotRepository;
import com.dptechcodes.erp.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepotService {

    private final DepotRepository depotRepository;
    private final CompanyRepository companyRepository;

    public DepotService(DepotRepository depotRepository, CompanyRepository companyRepository) {
        this.depotRepository = depotRepository;
        this.companyRepository = companyRepository;
    }

    public Depot saveDepot(Long companyId, Depot depot) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));

        String name = depot.getDepotName() == null ? "" : depot.getDepotName().trim();
        boolean exists = depotRepository.findByCompanyId(companyId).stream()
                .anyMatch(d -> d.getDepotName().trim().equalsIgnoreCase(name));
        if (exists) {
            throw new ResourceAlreadyExistsException("This company already has a depot named " + name);
        }

        depot.setDepotName(name);
        depot.setCompany(company);
        return depotRepository.save(depot);
    }

    public List<Depot> getAllDepots() {
        return depotRepository.findAll();
    }

    public List<Depot> getDepotsByCompany(Long companyId) {
        return depotRepository.findByCompanyId(companyId);
    }

    public Depot getDepotById(Long id) {
        return depotRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Depot not found"));
    }

    public void deleteDepot(Long id) {
        if (!depotRepository.existsById(id)) {
            throw new ResourceNotFoundException("Depot not found");
        }
        depotRepository.deleteById(id);
    }
}