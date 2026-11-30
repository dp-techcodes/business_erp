package com.dptechcodes.erp.controller;

import com.dptechcodes.erp.entity.Depot;
import com.dptechcodes.erp.service.DepotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depots")
public class DepotController {

    private final DepotService depotService;

    public DepotController(DepotService depotService) {
        this.depotService = depotService;
    }

    @PostMapping("/company/{companyId}")
    public Depot saveDepot(@PathVariable Long companyId, @RequestBody Depot depot) {
        return depotService.saveDepot(companyId, depot);
    }

    @GetMapping
    public List<Depot> getAllDepots() {
        return depotService.getAllDepots();
    }

    @GetMapping("/company/{companyId}")
    public List<Depot> getDepotsByCompany(@PathVariable Long companyId) {
        return depotService.getDepotsByCompany(companyId);
    }

    @GetMapping("/{id}")
    public Depot getDepotById(@PathVariable Long id) {
        return depotService.getDepotById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDepot(@PathVariable Long id) {
        depotService.deleteDepot(id);
        return "Depot deleted successfully.";
    }
}