package com.grumpy.job_search_crm.recruiter.controller;

import com.grumpy.job_search_crm.recruiter.service.RecruiterService;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;




@RestController
public class RecruiterController {
    private RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }
    
    @GetMapping("/api/recruiters")
    public List<Recruiter> getRecruiters() {
        return recruiterService.getRecruiters();
    }
    
    @GetMapping("/api/recruiters/{id}")
    public Recruiter getRecruiter(@PathVariable Long id) {
        return recruiterService.getRecruiter(id);
    }    

    @PostMapping("/api/recruiters")
    public Recruiter createRecruiter(@RequestBody Recruiter recruiter) {
        return recruiterService.createRecruiter(recruiter);
    }

    @PostMapping("/api/companies/{companyId}/recruiters")
    public Recruiter createRecruiterForCompany(@PathVariable Long companyId, @RequestBody Recruiter recruiter) {
        return recruiterService.createRecruiter(companyId, recruiter);
    }
    
    @PutMapping("/api/recruiters/{id}")
    public Recruiter updateRecruiter(@PathVariable Long id, @RequestBody Recruiter recruiter) {
        return recruiterService.updateRecruiter(id, recruiter);
    }
    
    @PutMapping("/api/companies/{companyId}/recruiters/{recruiterId}")
    public Recruiter addExistingRecruiterToCompany(@PathVariable Long companyId, @PathVariable Long recruiterId) {
        return recruiterService.addExistingRecruiterToCompany(companyId, recruiterId);
    }

    @DeleteMapping("/api/recruiters/{id}")
    public Recruiter deleteRecruiter(@PathVariable Long id) {
        return recruiterService.deleteRecruiter(id);
    }

    @DeleteMapping("/api/companies/{companyId}/recruiters/{recruiterId}")
    public Recruiter deleteRecruiterFromCompany(@PathVariable Long companyId, @PathVariable Long recruiterId) {
        Recruiter recruiter = recruiterService.getRecruiter(recruiterId);
        return recruiterService.deleteRecruiterFromCompany(companyId, recruiterId);
    }
}
