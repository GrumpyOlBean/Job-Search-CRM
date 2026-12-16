package com.grumpy.job_search_crm.recruiter.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.grumpy.job_search_crm.recruiter.repository.RecruiterRepository;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;
import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.company.service.CompanyService;

import com.grumpy.job_search_crm.exception.RecruiterEmptyNameException;
import com.grumpy.job_search_crm.exception.RecruiterNotFoundException;
import com.grumpy.job_search_crm.exception.RecruiterNotPartOfCompanyException;
import com.grumpy.job_search_crm.exception.RecruiterAlreadyExistsException;
import com.grumpy.job_search_crm.exception.CompanyIdDoesNotExistException;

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

    public Recruiter getRecruiterById(Long id) {
        return recruiterRepository.findById(id)
            .orElseThrow(() -> new RecruiterNotFoundException(id));
    }

    public Recruiter createRecruiter(Recruiter recruiter) {
        if (!isValidName(recruiter.getName())) {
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
        if (!isValidName(recruiter.getName())) {
            throw new RecruiterEmptyNameException();
        }
        if (recruiterRepository.findByName(recruiter.getName()).isPresent()) {
            throw new RecruiterAlreadyExistsException("Recruiter with name " + recruiter.getName() + " already exists");
        }

        Company existingCompany = companyService.getCompanyById(companyId);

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

        if (isValidName(recruiter.getName())) {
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
        Company existingCompany = companyService.getCompanyById(companyId);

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
        Company existingCompany = companyService.getCompanyById(companyId);

        Recruiter existingRecruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new RecruiterNotFoundException(recruiterId));

        if (existingRecruiter.getCompany() == null 
            || !existingRecruiter.getCompany().getId()
                .equals(existingCompany.getId())) {
                    throw new RecruiterNotPartOfCompanyException(recruiterId, companyId);
        }

        existingRecruiter.setCompany(null);
        existingCompany.getRecruiters().remove(existingRecruiter);
        recruiterRepository.save(existingRecruiter);

        return existingRecruiter;
    }

    private boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }
}