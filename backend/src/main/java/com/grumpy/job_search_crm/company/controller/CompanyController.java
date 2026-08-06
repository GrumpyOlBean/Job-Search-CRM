package com.grumpy.job_search_crm.company.controller;

import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.company.service.CompanyService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import java.util.List;




@RestController
@RequestMapping("/api/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }
    
    @GetMapping
    public List<Company> getCompanies() {
        return companyService.getCompanies();
    }

    @GetMapping("/{id}")
    public Company getByID(@PathVariable Long id) {
        return companyService.getCompanyByID(id);
    }

    /*
    @GetMapping(value = "/search", params = "name")
    public Company searchByName(@RequestParam String name) {
        return companyService.getCompanyByName(name);
    }
    */

    @GetMapping(value = "/search", params = "id")
    public Company searchById(@RequestParam Long id) {
        return companyService.getCompanyByID(id);
    }
    
    @PostMapping
    public Company createCompany(@Valid @RequestBody Company company) {
        return companyService.CreateCompany(company);
    }
    
    @PutMapping("/update/{id}")
    public Company updateCompanyData(@PathVariable Long id, @RequestBody Company company) {
        return companyService.UpdateCompany(id, company);
    }

    @DeleteMapping("/delete/{id}")
    public Company deleteCompany(@PathVariable Long id) {
        return companyService.deleteCompany(id);
    }
}
