package com.dptechcodes.erp.repository;

import com.dptechcodes.erp.entity.ErpModule;
import com.dptechcodes.erp.entity.Role;
import com.dptechcodes.erp.entity.RoleModulePermission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleModulePermissionRepository extends JpaRepository<RoleModulePermission, Long> {

    List<RoleModulePermission> findByRole(Role role);

    List<RoleModulePermission> findByModule(ErpModule module);

    Optional<RoleModulePermission> findByRoleAndModule(Role role, ErpModule module);

    Optional<RoleModulePermission> findByRoleRoleNameAndModuleModuleName(String roleName, String moduleName);
}