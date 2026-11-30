package com.dptechcodes.erp.controller;

import com.dptechcodes.erp.entity.UserAccess;
import com.dptechcodes.erp.service.UserAccessService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user-access")
public class UserAccessController {

    private final UserAccessService userAccessService;

    public UserAccessController(UserAccessService userAccessService) {
        this.userAccessService = userAccessService;
    }

    @PostMapping
    public UserAccess assignAccess(@RequestBody Map<String, Long> request) {
        return userAccessService.assignAccess(
                request.get("userId"),
                request.get("companyId"),
                request.get("depotId"),
                request.get("accountingYearId")
        );
    }

    @GetMapping
    public List<UserAccess> getAllAccess() {
        return userAccessService.getAllAccess();
    }

    // Called by the frontend right after login to see what this user is allowed to access
    @GetMapping("/me")
    public List<UserAccess> getMyAccess(Authentication authentication) {
        String username = authentication.getName();
        return userAccessService.getAccessForUsername(username);
    }

    @DeleteMapping("/{id}")
    public String deleteAccess(@PathVariable Long id) {
        userAccessService.deleteAccess(id);
        return "Access assignment deleted successfully.";
    }
}