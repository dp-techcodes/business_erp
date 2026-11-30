package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.Role;
import com.dptechcodes.erp.repository.RoleRepository;
import com.dptechcodes.erp.exception.ResourceAlreadyExistsException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role saveRole(Role role) {

        if (roleRepository.existsByRoleName(role.getRoleName())) {
            throw new ResourceAlreadyExistsException("Role already exists");
        }

        return roleRepository.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Role getRoleById(Long id) {
        return roleRepository.findById(id).orElse(null);
    }

    public Role updateRole(Long id, Role role) {

        Role existingRole = roleRepository.findById(id).orElse(null);

        if (existingRole != null) {
            existingRole.setRoleName(role.getRoleName());
            existingRole.setDescription(role.getDescription());
            existingRole.setActive(role.getActive());

            return roleRepository.save(existingRole);
        }

        return null;
    }

    public void deleteRole(Long id) {
        roleRepository.deleteById(id);
    }
}