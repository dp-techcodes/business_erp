package com.dptechcodes.erp.repository;

import com.dptechcodes.erp.entity.AccountingYear;
import com.dptechcodes.erp.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AccountingYearRepository extends JpaRepository<AccountingYear, Long> {
    List<AccountingYear> findByCompany(Company company);
    List<AccountingYear> findByCompanyId(Long companyId);
}