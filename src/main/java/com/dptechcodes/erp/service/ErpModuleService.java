package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.ErpModule;
import com.dptechcodes.erp.exception.ResourceAlreadyExistsException;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.ErpModuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ErpModuleService {

    private final ErpModuleRepository erpModuleRepository;

    public ErpModuleService(ErpModuleRepository erpModuleRepository) {
        this.erpModuleRepository = erpModuleRepository;
    }

    private ErpModule resolveParent(ErpModule parent) {
        if (parent == null || parent.getId() == null) {
            return null;
        }
        return erpModuleRepository.findById(parent.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Parent module not found"));
    }

    public ErpModule saveModule(ErpModule erpModule) {
        if (erpModuleRepository.existsByModuleName(erpModule.getModuleName())) {
            throw new ResourceAlreadyExistsException("Module already exists");
        }
        erpModule.setParent(resolveParent(erpModule.getParent()));
        if (erpModule.getSortOrder() == null) {
            erpModule.setSortOrder(0);
        }
        return erpModuleRepository.save(erpModule);
    }

    public List<ErpModule> getAllModules() {
        return erpModuleRepository.findAll();
    }

    public ErpModule getModuleById(Long id) {
        return erpModuleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));
    }

    public ErpModule updateModule(Long id, ErpModule erpModule) {
        ErpModule existing = getModuleById(id);

        erpModuleRepository.findByModuleName(erpModule.getModuleName()).ifPresent(other -> {
            if (!other.getId().equals(id)) {
                throw new ResourceAlreadyExistsException("A module with this name already exists");
            }
        });

        existing.setModuleName(erpModule.getModuleName());
        existing.setDescription(erpModule.getDescription());
        existing.setUrl(erpModule.getUrl());
        existing.setParent(resolveParent(erpModule.getParent()));
        existing.setSortOrder(erpModule.getSortOrder() == null ? 0 : erpModule.getSortOrder());
        existing.setActive(erpModule.getActive());
        return erpModuleRepository.save(existing);
    }

    public void deleteModule(Long id) {
        if (!erpModuleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Module not found");
        }
        erpModuleRepository.deleteById(id);
    }
}