package com.dptechcodes.erp.controller;

import com.dptechcodes.erp.entity.RoleModulePermission;
import com.dptechcodes.erp.service.RoleModulePermissionService;
import org.springframework.web.bind.annotation.*;
import com.dptechcodes.erp.dto.RoleModulePermissionRequest;

import java.util.List;

@RestController
@RequestMapping("/permissions")
public class RoleModulePermissionController {

    private final RoleModulePermissionService permissionService;

    public RoleModulePermissionController(RoleModulePermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @PostMapping
    public RoleModulePermission savePermission(@RequestBody RoleModulePermissionRequest request) {

        System.out.println("Post /permission called");
        return permissionService.savePermission(request);
    }

    @GetMapping
    public List<RoleModulePermission> getAllPermissions() {
        System.out.println("Get /permission called");
        return permissionService.getAllPermissions();
    }

    @GetMapping("/{id}")
    public RoleModulePermission getPermissionById(@PathVariable Long id) {
        return permissionService.getPermissionById(id);
    }

    @DeleteMapping("/{id}")
    public String deletePermission(@PathVariable Long id) {
        permissionService.deletePermission(id);
        return "Permission deleted successfully.";
    }
}