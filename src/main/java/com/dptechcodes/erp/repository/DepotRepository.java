package com.dptechcodes.erp.repository;

import com.dptechcodes.erp.entity.Depot;
import com.dptechcodes.erp.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DepotRepository extends JpaRepository<Depot, Long> {
    List<Depot> findByCompany(Company company);
    List<Depot> findByCompanyId(Long companyId);
}