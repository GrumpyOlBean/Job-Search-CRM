package com.grumpy.job_search_crm.recruiter.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.grumpy.job_search_crm.recruiter.repository.RecruiterRepository;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;
import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.company.service.CompanyService;


import com.grumpy.job_search_crm.exception.RecruiterEmptyNameException;
import com.grumpy.job_search_crm.exception.RecruiterNotFoundException;
import com.grumpy.job_search_crm.exception.RecruiterAlreadyExistsException;
import com.grumpy.job_search_crm.exception.RecruiterNotFoundException;

import com.grumpy.job_search_crm.exception.CompanyIdDoesNotExistException;
import com.grumpy.job_search_crm.exception.CompanyNotFoundException;

@Service
public class RecruiterService {
    
    private final RecruiterRepository recruiterRepository;
    private final CompanyService companyService;

    public RecruiterService(RecruiterRepository recruiterRepository, CompanyService companyService) {
        this.recruiterRepository = recruiterRepository;
        this.companyService = companyService;
    }

    public List<Recruiter> getRecruiters() {
        return recruiterRepository.findAll();
    }

    public Recruiter getRecruiterByID(Long id) {
        return recruiterRepository.findById(id)
            .orElseThrow(() -> new RecruiterNotFoundException(id));
    }

    public Recruiter createRecruiter(Recruiter recruiter) {
        if (recruiter.getName() == null || recruiter.getName().isEmpty()) {
            throw new RecruiterEmptyNameException();
        }
        
        if (recruiterRepository.findByName(recruiter.getName()).isPresent()) {
            throw new RecruiterAlreadyExistsException("Recruiter with name " + recruiter.getName() + " already exists");
        }
        return recruiterRepository.save(recruiter);
    }

    public Recruiter createRecruiter(Long companyId, Recruiter recruiter) {
        if (companyId == null || companyId <= 0) {
            throw new CompanyIdDoesNotExistException();
        }
        if (recruiter.getName() == null || recruiter.getName().isEmpty()) {
            throw new RecruiterEmptyNameException();
        }
        if (recruiterRepository.findByName(recruiter.getName()).isPresent()) {
            throw new RecruiterAlreadyExistsException("Recruiter with name " + recruiter.getName() + " already exists");
        }

        Company existingCompany = companyService.getCompanyByID(companyId);

        recruiter.setCompany(existingCompany);
        existingCompany.getRecruiters().add(recruiter);
        return recruiterRepository.save(recruiter);
    }

    public Recruiter getRecruiter(Long id) {
        return recruiterRepository.findById(id)
        .orElseThrow(() -> new RecruiterNotFoundException(id));
    }

    public Recruiter updateRecruiter(Long id, Recruiter recruiter) {
        Recruiter existingRecruiter = recruiterRepository.findById(id)
                .orElseThrow(() -> new RecruiterNotFoundException(id));

        if (recruiter.getName() != null) {
            existingRecruiter.setName(recruiter.getName());
        }
        if (recruiter.getEmail() != null) {
            existingRecruiter.setEmail(recruiter.getEmail());
        }
        if (recruiter.getPhoneNumber() != null) {
            existingRecruiter.setPhoneNumber(recruiter.getPhoneNumber());
        }

        return recruiterRepository.save(existingRecruiter);
    }

    public Recruiter addExistingRecruiterToCompany(Long companyId, Long recruiterId) {
        if (companyId == null || companyId <= 0) {
            throw new CompanyIdDoesNotExistException();
        }
        Company existingCompany = companyService.getCompanyByID(companyId);

        Recruiter existingRecruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new RecruiterNotFoundException(recruiterId));

        existingRecruiter.setCompany(existingCompany);
        existingCompany.getRecruiters().add(existingRecruiter);

        return recruiterRepository.save(existingRecruiter);
    }

    public Recruiter deleteRecruiter(Long id) {
        Recruiter existingRecruiter = recruiterRepository.findById(id)
                .orElseThrow(() -> new RecruiterNotFoundException(id));
        recruiterRepository.delete(existingRecruiter);

        return existingRecruiter;
    }

    public Recruiter deleteRecruiterFromCompany(Long companyId, Long recruiterId) {
        if (companyId == null || companyId <= 0) {
            throw new CompanyIdDoesNotExistException();
        }
        Company existingCompany = companyService.getCompanyByID(companyId);

        Recruiter existingRecruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new RecruiterNotFoundException(recruiterId));

        if (!existingRecruiter.getCompany().getId().equals(existingCompany.getId())) {
            throw new IllegalArgumentException("Recruiter does not belong to the specified company");
        }

        existingRecruiter.setCompany(null);
        existingCompany.getRecruiters().remove(existingRecruiter);
        recruiterRepository.save(existingRecruiter);

        return existingRecruiter;
    }

}
