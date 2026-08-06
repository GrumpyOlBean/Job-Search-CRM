package com.grumpy.job_search_crm.recruiter.controller;

import com.grumpy.job_search_crm.recruiter.service.RecruiterService;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.DeleteMapping;




@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {
    private RecruiterService recruiterService;

    public RecruiterController(RecruiterService recruiterService) {
        this.recruiterService = recruiterService;
    }
    
    @GetMapping("/{id}")
    public Recruiter getRecruiter(@PathVariable Long id) {
        return recruiterService.getRecruiter(id);
    }    

    @PostMapping
    public Recruiter createRecruiter(@RequestBody Recruiter recruiter) {
        return recruiterService.createRecruiter(recruiter);
    }

    @PostMapping("/{companyId}")
    public Recruiter createRecruiter(@PathVariable Long companyId, @RequestBody Recruiter recruiter) {
        return recruiterService.createRecruiter(companyId, recruiter);
    }
    

    @PutMapping("update/{id}")
    public Recruiter updateRecruiter(@PathVariable Long id, @RequestBody Recruiter recruiter) {
        return recruiterService.updateRecruiter(id, recruiter);
    }

    @DeleteMapping("/delete/{id}")
    public Recruiter deleteRecruiter(@PathVariable Long id) {
        return recruiterService.deleteRecruiter(id);
    }
}
