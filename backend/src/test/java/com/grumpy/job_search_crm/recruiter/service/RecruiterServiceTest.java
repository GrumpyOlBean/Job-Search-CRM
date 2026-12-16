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
import com.grumpy.job_search_crm.exception.RecruiterNotFoundException;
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
        Recruiter recruiter = createTestRecruiter("Doe");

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
        Recruiter recruiter = createTestRecruiter(null);

        // Act and Assert
        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

    @Test
    void testCreateRecruiterWhiteSpaceName() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("    ");

        // Act and Assert
        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }


    @Test
    void testCreateRecruiterInCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter("Doe");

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
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter(null);

        // Act and Assert
        Company savedCompany = companyService.createCompany(company);

        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(company.getId(), recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

    @Test
    void testCreateRecruiterWhiteSpaceNameInCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter("    ");

        // Act and Assert
        Company savedCompany = companyService.createCompany(company);

        assertThrows(RecruiterEmptyNameException.class, () -> {
            recruiterService.createRecruiter(company.getId(), recruiter);
        });

        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

    @Test
    void testGetExistingRecruiter() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);
        Recruiter retrievedRecruiter = recruiterService.getRecruiter(savedRecruiter.getId());

        // Assert
        assertNotNull(savedRecruiter);
        assertEquals(retrievedRecruiter.getId(), savedRecruiter.getId());
        assertEquals(retrievedRecruiter.getName(), savedRecruiter.getName());
        assertEquals(retrievedRecruiter.getEmail(), savedRecruiter.getEmail());
        assertEquals(retrievedRecruiter.getLinkedInProfile(), savedRecruiter.getLinkedInProfile());
        assertEquals(retrievedRecruiter.getPhoneNumber(), savedRecruiter.getPhoneNumber());
        assertEquals(retrievedRecruiter.getNotes(), savedRecruiter.getNotes());
        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testGetNonExistingRecruiter() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);

        // Assert
        assertThrows(RecruiterNotFoundException.class, () -> {
            recruiterService.getRecruiter(savedRecruiter.getId() + 1);
        });

        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testUpdateExistingRecruiter() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");
        Recruiter updateData = createTestRecruiter("Updated Doe");

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);
        Recruiter updatedRecruiter = recruiterService.updateRecruiter(savedRecruiter.getId(), updateData);

        // Assert
        assertNotNull(savedRecruiter);
        assertNotNull(updatedRecruiter);
        assertEquals(savedRecruiter.getId(), updatedRecruiter.getId());
        assertEquals("Updated Doe", updatedRecruiter.getName());
        assertEquals(updatedRecruiter.getId(), savedRecruiter.getId());
        assertEquals(updatedRecruiter.getName(), savedRecruiter.getName());
        assertEquals(updatedRecruiter.getEmail(), savedRecruiter.getEmail());
        assertEquals(updatedRecruiter.getLinkedInProfile(), savedRecruiter.getLinkedInProfile());
        assertEquals(updatedRecruiter.getPhoneNumber(), savedRecruiter.getPhoneNumber());
        assertEquals(updatedRecruiter.getNotes(), savedRecruiter.getNotes());
        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testUpdateExistingRecruiterPartial() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");
        Recruiter updateData = new Recruiter(
            "Updated Doe", 
            null, 
            null, 
            null, 
            null
        );

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);
        Recruiter updatedRecruiter = recruiterService.updateRecruiter(savedRecruiter.getId(), updateData);

        // Assert
        assertNotNull(savedRecruiter);
        assertNotNull(updatedRecruiter);
        assertEquals(savedRecruiter.getId(), updatedRecruiter.getId());
        assertEquals("Updated Doe", updatedRecruiter.getName());
        assertEquals(updatedRecruiter.getId(), savedRecruiter.getId());
        assertEquals(updatedRecruiter.getName(), savedRecruiter.getName());
        assertEquals(updatedRecruiter.getEmail(), savedRecruiter.getEmail());
        assertEquals(updatedRecruiter.getLinkedInProfile(), savedRecruiter.getLinkedInProfile());
        assertEquals(updatedRecruiter.getPhoneNumber(), savedRecruiter.getPhoneNumber());
        assertEquals(updatedRecruiter.getNotes(), savedRecruiter.getNotes());
        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testUpdateNonExistingRecruiter() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);

        // Assert
        assertThrows(RecruiterNotFoundException.class, () -> {
            recruiterService.updateRecruiter(savedRecruiter.getId() + 1, createTestRecruiter("Non-Existing Doe"));
        });

        assertEquals(recruiterService.getRecruiters().size(), 1);
    }

    @Test
    void testAddExistingRecruiterToCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act
        Company savedCompany = companyService.createCompany(company);
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);
        Recruiter updatedRecruiter = recruiterService.addExistingRecruiterToCompany(savedCompany.getId(), savedRecruiter.getId());

        // Assert
        assertNotNull(savedCompany);
        assertNotNull(savedRecruiter);
        assertNotNull(updatedRecruiter);
        assertEquals(savedRecruiter.getId(), updatedRecruiter.getId());
        assertEquals(savedCompany.getId(), updatedRecruiter.getCompany().getId());
        assertEquals(1, companyService.getRecruitersByCompanyById(savedCompany.getId()).size());
    }

    @Test
    void testAddNonExistingRecruiterToCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act 
        Company savedCompany = companyService.createCompany(company);
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);

        // Assert
        assertThrows(RecruiterNotFoundException.class, () -> {
            recruiterService.addExistingRecruiterToCompany(savedCompany.getId(), savedRecruiter.getId() + 1);
        });
        assertEquals(0, companyService.getRecruitersByCompanyById(savedCompany.getId()).size());
    }

    @Test
    void testAddExistingRecruiterToNonExistingCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act 
        Company savedCompany = companyService.createCompany(company);
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);

        // Assert
        assertThrows(CompanyNotFoundException.class, () -> {
            recruiterService.addExistingRecruiterToCompany(savedCompany.getId() + 1, savedRecruiter.getId());
        });
        assertEquals(0, companyService.getRecruitersByCompanyById(savedCompany.getId()).size());
    }

    @Test
    void testDeleteExistingRecruiter() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);
        Recruiter deletedRecruiter = recruiterService.deleteRecruiter(savedRecruiter.getId());

        // Assert
        assertNotNull(savedRecruiter);
        assertNotNull(deletedRecruiter);
        assertEquals(savedRecruiter.getId(), deletedRecruiter.getId());
        assertEquals(recruiterService.getRecruiters().size(), 0);
    }

    @Test
    void testDeleteNonExistingRecruiter() {
        // Arrange
        Recruiter recruiter = createTestRecruiter("Doe");

        // Act
        Recruiter savedRecruiter = recruiterService.createRecruiter(recruiter);

        // Assert
        assertThrows(RecruiterNotFoundException.class, () -> {
            recruiterService.deleteRecruiter(savedRecruiter.getId() + 1);
        });
    }

    @Test
    void testDeleteRecruiterFromCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Recruiter recruiter = createTestRecruiter("Doe");
        Recruiter recruiter2 = createTestRecruiter("John");

        // Act
        Company savedCompany = companyService.createCompany(company);
        Recruiter savedRecruiter1 = recruiterService.createRecruiter(savedCompany.getId(), recruiter);
        Recruiter savedRecruiter2 = recruiterService.createRecruiter(savedCompany.getId(), recruiter2);
        Recruiter deletedRecruiter = recruiterService.deleteRecruiterFromCompany(savedCompany.getId(), savedRecruiter1.getId());

        // Assert
        assertNotNull(savedCompany);
        assertNotNull(savedRecruiter1);
        assertNotNull(deletedRecruiter);
        assertEquals(savedRecruiter1.getId(), deletedRecruiter.getId());
        assertEquals(1, companyService.getRecruitersByCompanyById(savedCompany.getId()).size());
        assertEquals(savedRecruiter2.getId(), companyService.getRecruitersByCompanyById(savedCompany.getId()).get(0).getId());
    }


    private Company createTestCompany(String name) {
        return new Company(
            name,
            "www.testcompany.com",
            "Technology",
            "123 Test St",
            "Test Company Description"
        );
    }

    private Recruiter createTestRecruiter(String name) {
        return new Recruiter(
            name,
            "john.doe@example.com",
            "https://www.linkedin.com/in/johndoe",
            "123-456-7890",
            "Notes about John Doe"
        );
    }
            
}
