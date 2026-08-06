package com.grumpy.job_search_crm.company.repository;

import com.grumpy.job_search_crm.company.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

    Optional<Company> findByName(String name); 
    Optional<Company> findById(String id); 
}

