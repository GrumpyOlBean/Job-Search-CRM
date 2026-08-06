package com.grumpy.job_search_crm.recruiter.repository;

import com.grumpy.job_search_crm.recruiter.entity.Recruiter;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    
    Optional<Recruiter> findByName(String name);
    Optional<Recruiter> findById(Long id);
    
}
