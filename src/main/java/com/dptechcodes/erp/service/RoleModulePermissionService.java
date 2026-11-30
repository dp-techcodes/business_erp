package com.dptechcodes.erp.service;

import com.dptechcodes.erp.dto.RoleModulePermissionRequest;
import com.dptechcodes.erp.entity.ErpModule;
import com.dptechcodes.erp.entity.Role;
import com.dptechcodes.erp.entity.RoleModulePermission;
import com.dptechcodes.erp.exception.ResourceAlreadyExistsException;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.ErpModuleRepository;
import com.dptechcodes.erp.repository.RoleModulePermissionRepository;
import com.dptechcodes.erp.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleModulePermissionService {

    private final RoleModulePermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final ErpModuleRepository moduleRepository;

    public RoleModulePermissionService(
            RoleModulePermissionRepository permissionRepository,
            RoleRepository roleRepository,
            ErpModuleRepository moduleRepository) {
        this.permissionRepository = permissionRepository;
        this.roleRepository = roleRepository;
        this.moduleRepository = moduleRepository;
    }

    public RoleModulePermission savePermission(RoleModulePermissionRequest request) {
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));

        ErpModule module = moduleRepository.findById(request.getModuleId())
                .orElseThrow(() -> new ResourceNotFoundException("Module not found"));

        permissionRepository.findByRoleAndModule(role, module).ifPresent(existing -> {
            throw new ResourceAlreadyExistsException(
                "A permission entry already exists for this role and module. Update it instead.");
        });

        RoleModulePermission permission = new RoleModulePermission();
        permission.setRole(role);
        permission.setModule(module);
        permission.setCanView(request.getCanView());
        permission.setCanCreate(request.getCanCreate());
        permission.setCanUpdate(request.getCanUpdate());
        permission.setCanDelete(request.getCanDelete());

        return permissionRepository.save(permission);
    }

    public List<RoleModulePermission> getAllPermissions() {
        return permissionRepository.findAll();
    }

    public RoleModulePermission getPermissionById(Long id) {
        return permissionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permission not found"));
    }

    public void deletePermission(Long id) {
        if (!permissionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Permission not found");
        }
        permissionRepository.deleteById(id);
    }
}