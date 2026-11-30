package com.dptechcodes.erp.repository;

import com.dptechcodes.erp.entity.ErpModule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ErpModuleRepository extends JpaRepository<ErpModule, Long> {

    Optional<ErpModule> findByModuleName(String moduleName);

    boolean existsByModuleName(String moduleName);
}