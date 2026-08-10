package com.grumpy.job_search_crm.recruiter.entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import com.fasterxml.jackson.annotation.JsonBackReference;

import com.grumpy.job_search_crm.company.entity.Company;

@Entity
public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "company_id", nullable = true)
    @JsonBackReference
    private Company company;

    @Size(max = 255, message = "Recruiter name must be less than 255 characters")
    @NotBlank(message = "Recruiter name is required")
    private String name;
    
    @Size(max = 255, message = "Email must be less than 255 characters")
    private String email;

    @Size(max = 255, message = "LinkedIn profile must be less than 255 characters")
    private String linkedInProfile;
    
    @Size(max = 20, message = "Phone number must be less than 20 characters")
    private String phoneNumber;
    
    @Size(max = 1023, message = "Notes must be less than 1023 characters")
    private String notes;

    public Recruiter() {
    }

    public Recruiter(Long id, String name, String email, String linkedInProfile, String phoneNumber, String notes) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.linkedInProfile = linkedInProfile; 
        this.phoneNumber = phoneNumber;
        this.notes = notes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Company getCompany() {
        return company;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public String getLinkedInProfile() {
        return linkedInProfile;
    }

    public void setLinkedInProfile(String linkedInProfile) {
        this.linkedInProfile = linkedInProfile;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
