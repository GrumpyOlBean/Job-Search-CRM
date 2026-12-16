package com.grumpy.job_search_crm.company.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.company.repository.CompanyRepository;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;

import com.grumpy.job_search_crm.exception.CompanyNotFoundException;
import com.grumpy.job_search_crm.exception.CompanyDuplicateException;
import com.grumpy.job_search_crm.exception.CompanyEmptyNameException;
import com.grumpy.job_search_crm.exception.CompanyIdDoesNotExistException;


@Service
public class CompanyService {
    
    private final CompanyRepository companyRepository;
    private final List<Recruiter> recruiters;

    public CompanyService(CompanyRepository companyRepository, List<Recruiter> recruiters) {
        this.companyRepository = companyRepository;
        this.recruiters = recruiters;
    }

    public List<Company> getCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompanyById(Long id) {
        if (id == null || id <= 0) {
            throw new CompanyIdDoesNotExistException();
        }
        return companyRepository.findById(id)
            .orElseThrow(() -> new CompanyNotFoundException(id));
    }

    public List<Recruiter> getRecruitersByCompanyById(Long companyId) {
        Company company = getCompanyById(companyId);
        return company.getRecruiters();
    }
    
    public Company getCompanyByName(String name) {
        if (!isValidName(name)) {
            throw new CompanyEmptyNameException();
        }
        return companyRepository.findByName(name)
            .orElseThrow(() -> new CompanyNotFoundException(name));
    }    

    public Company createCompany(Company company) {
        if (!isValidName(company.getName())) {
            throw new CompanyEmptyNameException();
        }

        if (isDuplicateName(company.getName())) {
            throw new CompanyDuplicateException(company.getName());
        }

        return companyRepository.save(company);
    }

    public Company updateCompany(Long id, Company company) {
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() -> new CompanyNotFoundException(id));
        if (!isValidName(company.getName())) {
            throw new CompanyEmptyNameException();
        }
        if (isDuplicateName(company.getName())) {
            throw new CompanyDuplicateException(company.getName());
        }

        if(company.getName() != null) {
            existingCompany.setName(company.getName());
        }
        if(company.getWebsite() != null) {
            existingCompany.setWebsite(company.getWebsite());
        }
        if(company.getIndustry() != null) {
            existingCompany.setIndustry(company.getIndustry());
        }
        if(company.getLocation() != null) {
            existingCompany.setLocation(company.getLocation());
        }

        return companyRepository.save(existingCompany);
    }

    public Company deleteCompany(Long id) {
        if (id == null || id <= 0) {
            throw new CompanyIdDoesNotExistException();
        }
        Company existingCompany = companyRepository.findById(id)
                .orElseThrow(() -> new CompanyNotFoundException(id));
        companyRepository.delete(existingCompany);
        
        return existingCompany;
    }

    private boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    private boolean isDuplicateName(String name) {
        for (Company company : companyRepository.findAll()) {
            if (company.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return false;
    }
}
