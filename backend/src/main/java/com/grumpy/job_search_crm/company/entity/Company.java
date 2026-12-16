package com.grumpy.job_search_crm.company.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.List;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;

@Entity
public class Company {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "company")
    @JsonManagedReference
    private List<Recruiter> recruiters;

    @NotBlank(message = "Company name is required")
    @Column(unique = true, nullable = false)
    private String name;

    @Size(max = 255, message = "Website URL must be less than 255 characters")
    private String website;
    
    @Size(max = 255, message = "Industry must be less than 255 characters")
    private String industry;
    
    @Size(max = 255, message = "Location must be less than 255 characters")
    private String location;

    @Size(max = 1023, message = "Notes must be less than 1023 characters")
    private String notes;

    public Company() {
    }

    public Company(String name, String website, String industry, String location, String notes) {
        this.name = name;
        this.website = website;
        this.industry = industry;
        this.location = location;
        this.notes = notes;

        recruiters = new java.util.ArrayList<>();
    }

    public Long getId() {
        return id;
    }   

    public String getName() {
        return name;
    }  

    public String getWebsite() {
        return website;
    }

    public String getIndustry() {
        return industry;
    }

    public String getLocation() {
        return location;
    }  

    public void setName(String name) {
        this.name = name;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public List<Recruiter> getRecruiters() {
        return recruiters;
    }

    public void setRecruiters(List<Recruiter> recruiters) {
        this.recruiters = recruiters;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}