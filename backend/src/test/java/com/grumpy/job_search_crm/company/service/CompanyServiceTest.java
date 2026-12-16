package com.grumpy.job_search_crm.company.service;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.exception.CompanyDuplicateException;
import com.grumpy.job_search_crm.exception.CompanyEmptyNameException;
import com.grumpy.job_search_crm.exception.CompanyIdDoesNotExistException;
import com.grumpy.job_search_crm.exception.CompanyNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class CompanyServiceTest {

    @Autowired
    private CompanyService companyService;

    @Test
    void testGetCompaniesEmpty() {
        assertTrue(companyService.getCompanies().isEmpty());
    }

    @Test
    void testCreateCompany() {
        // Arrange
        Company company = createTestCompany("Test Company 1");

        // Act
        Company savedCompany = companyService.createCompany(company);

        // Assert
        assertNotNull(savedCompany);
        assertNotNull(savedCompany.getId());
        assertEquals(company.getName(), savedCompany.getName());
        assertEquals(company.getWebsite(), savedCompany.getWebsite());
    }

    @Test
    void testGetCompanies() {
        // Arrange
        companyService.createCompany(createTestCompany("Test Company 1"));
        companyService.createCompany(createTestCompany("Test Company 2"));

        // Act
        List<Company> companies = companyService.getCompanies();

        // Assert
        assertEquals(2, companies.size());

        assertTrue(companies.stream()
                .anyMatch(c -> c.getName().equals("Test Company 1")));

        assertTrue(companies.stream()
                .anyMatch(c -> c.getName().equals("Test Company 2")));
    }

    @Test
    void testCreateDuplicateCompany() {
        // Arrange
        companyService.createCompany(createTestCompany("Test Company"));

        Company duplicate = createTestCompany("Test Company");

        // Act and Assert
        assertThrows(CompanyDuplicateException.class, () -> {
            companyService.createCompany(duplicate);
        });

        assertEquals(1, companyService.getCompanies().size());
    }

    @Test
    void testCreateCompanyEmptyName() {
        // Arrange
        Company company = createTestCompany("");

        // Act and Assert
        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.createCompany(company);
        });

        assertTrue(companyService.getCompanies().isEmpty());
    }

    @Test
    void testCreateCompanyNullName() {
        // Arrange
        Company company = createTestCompany(null);

        // Act and Assert
        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.createCompany(company);
        });

        assertTrue(companyService.getCompanies().isEmpty());
    }

    @Test
    void testCreateCompanyWhiteSpaceName() {
        // Arrange
        Company company = createTestCompany(" ");

        // Act and Assert
        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.createCompany(company);
        });

        assertTrue(companyService.getCompanies().isEmpty());
    }

    @Test
    void testCreateCompanyDuplicateName() {
        // Arrange
        Company company1 = createTestCompany("Test Company");
        Company company2 = createTestCompany("Test Company");

        // Act
        companyService.createCompany(company1);

        // Assert
        assertThrows(CompanyDuplicateException.class, () -> {
            companyService.createCompany(company2);
        });

        assertTrue(companyService.getCompanies().size() == 1);
    }

    @Test
    void testGetCompanyByName() {
        // Arrange
        companyService.createCompany(createTestCompany("Test Company 1"));
        companyService.createCompany(createTestCompany("Test Company 2"));

        // Act
        List<Company> companies = companyService.getCompanies();

        // Assert
        assertEquals(2, companies.size());

        assertTrue(companies.stream()
                .anyMatch(c -> c.getName().equals("Test Company 1")));

        assertTrue(companies.stream()
                .anyMatch(c -> c.getName().equals("Test Company 2")));
    }

    @Test
    void testGetCompanyByEmptyName() {
        // Arrange
        companyService.createCompany(createTestCompany("Test Company 1"));
        companyService.createCompany(createTestCompany("Test Company 2"));

        // Act
        List<Company> companies = companyService.getCompanies();

        // Assert
        assertEquals(2, companies.size());

        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.getCompanyByName("");
        });

        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.getCompanyByName("   ");
        });
    }

    @Test
    void testGetCompanyByNullName() {
        // Arrange
        companyService.createCompany(createTestCompany("Test Company 1"));
        companyService.createCompany(createTestCompany("Test Company 2"));

        // Act
        List<Company> companies = companyService.getCompanies();

        // Assert
        assertEquals(2, companies.size());

        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.getCompanyByName(null);
        });
    }

    @Test
    void testGetCompanyByNonExistentName() {
        // Arrange
        companyService.createCompany(createTestCompany("Test Company 1"));
        companyService.createCompany(createTestCompany("Test Company 2"));

        // Act
        List<Company> companies = companyService.getCompanies();

        // Assert
        assertEquals(2, companies.size());

        assertFalse(companies.stream()
                .anyMatch(c -> c.getName().equals("Test Company 3")));

        assertFalse(companies.stream()
                .anyMatch(c -> c.getName().equals("Test Company 4")));
    }

    @Test
    void testUpdateExistingCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Company savedCompany = companyService.createCompany(company);
        Company updatedCompanyData = new Company(
            "Updated Company",
            "www.updatedcompany.com",
            "Updated Industry",
            "456 Updated St",
            "Updated Company Description"
        );

        // Act
        Company updatedCompany = companyService.updateCompany(savedCompany.getId(), updatedCompanyData);

        // Assert
        assertNotNull(updatedCompany);
        assertEquals(savedCompany.getId(), updatedCompany.getId());
        assertEquals("www.updatedcompany.com", updatedCompany.getWebsite());
        assertEquals("Updated Industry", updatedCompany.getIndustry());
        assertEquals("456 Updated St", updatedCompany.getLocation());
    }

    @Test
    void testUpdateNonExistingCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Company savedCompany = companyService.createCompany(company);
        Company updatedCompanyData = new Company(
            "Updated Company",
            "www.updatedcompany.com",
            "Updated Industry",
            "456 Updated St",
            "Updated Company Description"
        );

        // Assert
        assertThrows(CompanyNotFoundException.class, () -> {
            companyService.updateCompany(savedCompany.getId() + 999, updatedCompanyData);
        });
    }

    @Test
    void testUpdatePartial() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Company savedCompany = companyService.createCompany(company);
        Company updatedCompanyData = new Company(
            "New Updated Company",
            "www.newupdatedcompany.com",
            null,
            null,
            null
        );

        // Act
        Company updatedCompany = companyService.updateCompany(savedCompany.getId(), updatedCompanyData);

        // Assert
        assertNotNull(updatedCompany);
        assertEquals(savedCompany.getId(), updatedCompany.getId());
        assertEquals("New Updated Company", updatedCompany.getName());
        assertEquals("www.newupdatedcompany.com", updatedCompany.getWebsite());
        assertEquals("Technology", updatedCompany.getIndustry());
        assertEquals("123 Test St", updatedCompany.getLocation());
    }

    @Test
    void testUpdateDuplicateName() {
        // Arrange
        Company company1 = createTestCompany("Test Company");
        Company company2 = createTestCompany("Another Company");
        Company savedCompany1 = companyService.createCompany(company1);
        Company savedCompany2 = companyService.createCompany(company2);
        Company updatedCompanyData = new Company(
            "Another Company",
            "www.newupdatedcompany.com",
            null,
            null,
            null
        );

        // Act and Assert
        assertThrows(CompanyDuplicateException.class, () -> {
            companyService.updateCompany(savedCompany1.getId(), updatedCompanyData);
        });

        assertTrue(companyService.getCompanies().size() == 2);
    }

    @Test
    void testUpdateInvalidName() {
        // Arrange
        Company company1 = createTestCompany("Test Company");
        Company savedCompany1 = companyService.createCompany(company1);
        Company updatedCompanyData = new Company(
            "",
            "www.newupdatedcompany.com",
            null,
            null,
            null
        );

        // Act and Assert
        assertThrows(CompanyEmptyNameException.class, () -> {
            companyService.updateCompany(savedCompany1.getId(), updatedCompanyData);
        });

        assertTrue(companyService.getCompanies().size() == 1);
    }

    @Test
    void testDeleteExistingCompany() {
        // Arrange
        Company company1 = createTestCompany("Test Company");
        Company savedCompany1 = companyService.createCompany(company1);
        Company company2 = createTestCompany("Another Company");
        Company savedCompany2 = companyService.createCompany(company2);
        Company company3 = createTestCompany("Yet Another Company");
        Company savedCompany3 = companyService.createCompany(company3);

        // Act
        companyService.deleteCompany(savedCompany2.getId());

        // Assert
        assertTrue(companyService.getCompanies().size() == 2);
        
        assertTrue(companyService.getCompanies().stream()
                .anyMatch(c -> c.getId().equals(savedCompany1.getId())));
        assertTrue(companyService.getCompanies().stream()
                .anyMatch(c -> c.getName().equals("Test Company")));
        assertTrue(companyService.getCompanies().stream()
                .anyMatch(c -> c.getId().equals(savedCompany3.getId())));        
        assertTrue(companyService.getCompanies().stream()
                .anyMatch(c -> c.getName().equals("Yet Another Company")));
        assertFalse(companyService.getCompanies().stream()
                .anyMatch(c -> c.getId().equals(savedCompany2.getId())));
        assertFalse(companyService.getCompanies().stream()
                .anyMatch(c -> c.getName().equals("Another Company")));
        
        assertThrows(CompanyNotFoundException.class, () -> {
            companyService.getCompanyByName("Another Company");
        });
        assertThrows(CompanyNotFoundException.class, () -> {
            companyService.getCompanyById(savedCompany2.getId());
        });
    }

    @Test
    void testDeleteNonExistingCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Company savedCompany = companyService.createCompany(company);

        // Act and Assert
        assertThrows(CompanyNotFoundException.class, () -> {
            companyService.deleteCompany(savedCompany.getId() + 1);
        });

        // Assert
        assertTrue(companyService.getCompanies().size() == 1);
    }

    @Test
    void testDeleteNullCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Company savedCompany = companyService.createCompany(company);

        // Act and Assert
        assertThrows(CompanyIdDoesNotExistException.class, () -> {
            companyService.deleteCompany(null);
        });

        // Assert
        assertTrue(companyService.getCompanies().size() == 1);
    }

    @Test
    void testDeleteNegativeCompany() {
        // Arrange
        Company company = createTestCompany("Test Company");
        Company savedCompany = companyService.createCompany(company);

        // Act and Assert
        assertThrows(CompanyIdDoesNotExistException.class, () -> {
            companyService.deleteCompany(-1L);
        });

        // Assert
        assertTrue(companyService.getCompanies().size() == 1);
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
}