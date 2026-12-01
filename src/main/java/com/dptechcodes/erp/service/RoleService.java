package com.dptechcodes.erp.service;

import com.dptechcodes.erp.entity.Role;
import com.dptechcodes.erp.exception.ResourceAlreadyExistsException;
import com.dptechcodes.erp.exception.ResourceNotFoundException;
import com.dptechcodes.erp.repository.RoleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public Role saveRole(Role role) {
        String name = role.getRoleName() == null ? "" : role.getRoleName().trim();
        if (roleRepository.existsByRoleName(name)) {
            throw new ResourceAlreadyExistsException("Role already exists");
        }
        role.setRoleName(name);
        if (role.getActive() == null) {
            role.setActive(true);
        }
        return roleRepository.save(role);
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Role getRoleById(Long id) {
        return roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found"));
    }

    public Role updateRole(Long id, Role role) {
        Role existing = getRoleById(id);

        String name = role.getRoleName() == null ? "" : role.getRoleName().trim();
        roleRepository.findByRoleName(name).ifPresent(other -> {
            if (!other.getId().equals(id)) {
                throw new ResourceAlreadyExistsException("A role with this name already exists");
            }
        });

        existing.setRoleName(name);
        existing.setDescription(role.getDescription());
        if (role.getActive() != null) {
            existing.setActive(role.getActive());
        }
        return roleRepository.save(existing);
    }

    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Role not found");
        }
        roleRepository.deleteById(id);
    }
}