package com.dptechcodes.erp.controller;

import com.dptechcodes.erp.entity.ErpModule;
import com.dptechcodes.erp.service.ErpModuleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modules")
public class ErpModuleController {

    private final ErpModuleService erpModuleService;

    public ErpModuleController(ErpModuleService erpModuleService) {
        this.erpModuleService = erpModuleService;
    }

    @PostMapping
    public ErpModule saveModule(@RequestBody ErpModule erpModule) {
        return erpModuleService.saveModule(erpModule);
    }

    @GetMapping
    public List<ErpModule> getAllModules() {
        return erpModuleService.getAllModules();
    }

    @GetMapping("/{id}")
    public ErpModule getModuleById(@PathVariable Long id) {
        return erpModuleService.getModuleById(id);
    }

    @PutMapping("/{id}")
    public ErpModule updateModule(@PathVariable Long id,
                                  @RequestBody ErpModule erpModule) {
        return erpModuleService.updateModule(id, erpModule);
    }

    @DeleteMapping("/{id}")
    public String deleteModule(@PathVariable Long id) {
        erpModuleService.deleteModule(id);
        return "Module deleted successfully.";
    }
}