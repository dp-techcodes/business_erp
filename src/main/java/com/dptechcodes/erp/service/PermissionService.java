package com.dptechcodes.erp.service;

import org.springframework.stereotype.Service;

import com.dptechcodes.erp.entity.RoleModulePermission;
import com.dptechcodes.erp.entity.User;
import com.dptechcodes.erp.repository.RoleModulePermissionRepository;
import com.dptechcodes.erp.repository.UserRepository;
import com.dptechcodes.erp.entity.ErpModule;

@Service
public class PermissionService {

    private final UserRepository userRepository;
    private final RoleModulePermissionRepository permissionRepository;

    public PermissionService(UserRepository userRepository,
                             RoleModulePermissionRepository permissionRepository) {

        this.userRepository = userRepository;
        this.permissionRepository = permissionRepository;
    }

    public boolean hasViewPermission(String username, String moduleName) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        RoleModulePermission permission =
                permissionRepository.findByRoleRoleNameAndModuleModuleName(
                        user.getRole().getRoleName(),
                        moduleName
                ).orElse(null);

        return permission != null && Boolean.TRUE.equals(permission.getCanView());
    }
}