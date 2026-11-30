package com.dptechcodes.erp.controller;

import com.dptechcodes.erp.entity.AccountingYear;
import com.dptechcodes.erp.service.AccountingYearService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounting-years")
public class AccountingYearController {

    private final AccountingYearService accountingYearService;

    public AccountingYearController(AccountingYearService accountingYearService) {
        this.accountingYearService = accountingYearService;
    }

    @PostMapping("/company/{companyId}")
    public AccountingYear saveAccountingYear(@PathVariable Long companyId, @RequestBody AccountingYear accountingYear) {
        return accountingYearService.saveAccountingYear(companyId, accountingYear);
    }

    @GetMapping
    public List<AccountingYear> getAllAccountingYears() {
        return accountingYearService.getAllAccountingYears();
    }

    @GetMapping("/company/{companyId}")
    public List<AccountingYear> getAccountingYearsByCompany(@PathVariable Long companyId) {
        return accountingYearService.getAccountingYearsByCompany(companyId);
    }

    @DeleteMapping("/{id}")
    public String deleteAccountingYear(@PathVariable Long id) {
        accountingYearService.deleteAccountingYear(id);
        return "Accounting year deleted successfully.";
    }
}