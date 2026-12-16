package com.grumpy.job_search_crm.recruiter.service;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.company.service.CompanyService;
import com.grumpy.job_search_crm.exception.CompanyDuplicateException;
import com.grumpy.job_search_crm.exception.CompanyEmptyNameException;
import com.grumpy.job_search_crm.exception.CompanyIdDoesNotExistException;
import com.grumpy.job_search_crm.exception.CompanyNotFoundException;
import com.grumpy.job_search_crm.exception.RecruiterEmptyNameException;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class RecruiterServiceTest {
    
    @Autowired
    private CompanyService companyService;

    @Autowired
    private RecruiterService recruiterService;

    @Test
    void testGetRecruiters() {
        List<Recruiter> recruiters = recruiterService.getRecruiters();
        assertNotNull(recruiters);
    }

    @Test
    void testCreateRecruiter() {
        // Arrange
        Recruiter recruiter = new Recruiter(
            "Doe",
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);

        // Assert
        assertNotNull(savedRecruiter);
        assertEquals("Doe", savedRecruiter.getName());
        assertEquals("john.doe@example.com", savedRecruiter.getEmail());
        assertEquals("https://www.linkedin.com/in/johndoe", savedRecruiter.getLinkedInProfile());
        assertEquals("123-456-7890", savedRecruiter.getPhoneNumber());
        assertEquals("Notes about John Doe", savedRecruiter.getNotes());
        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testCreateRecruiterNullName() {
        // Arrange
        Recruiter recruiter = new Recruiter(
            null,
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );

        // Act and Assert
        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

    @Test
    void testCreateRecruiterWhiteSpaceName() {
        // Arrange
        Recruiter recruiter = new Recruiter(
            "   ",
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );

        // Act and Assert
        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

/*
    @Test
    void testCreateRecruiterInCompany() {
        // Arrange
        Company company = new Company(
            "Test Company",
            "123 Test St",
            "A test company for unit testing",
            "https://www.testcompany.com",
            "https://www.linkedin.com/company/testcompany"
        );
        Recruiter recruiter = new Recruiter(
            "Doe",
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );

        // Act
        Company savedCompany = companyService.createCompany(company);
        Recruiter savedRecruiter = recruiterService.createRecruiter(savedCompany.getId(), recruiter);

        // Assert
        assertNotNull(savedRecruiter);
        assertNotNull(savedCompany);
        assertNotNull(companyService.getRecruitersByCompanyById(savedCompany.getId()));

        assertEquals(1, companyService.getRecruitersByCompanyById(savedCompany.getId()).size());
        assertEquals("Doe", savedRecruiter.getName());
        assertEquals("john.doe@example.com", savedRecruiter.getEmail());
        assertEquals("https://www.linkedin.com/in/johndoe", savedRecruiter.getLinkedInProfile());
        assertEquals("123-456-7890", savedRecruiter.getPhoneNumber());
        assertEquals("Notes about John Doe", savedRecruiter.getNotes());
        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testCreateRecruiterNullNameInCompany() {
        // Arrange
        Recruiter recruiter = new Recruiter(
            null,
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );

        // Act and Assert
        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

    @Test
    void testCreateRecruiterWhiteSpaceNameInCompany() {
        // Arrange
        Recruiter recruiter = new Recruiter(
            "   ",
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );

        // Act and Assert
        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }
*/

}
