package com.grumpy.job_search_crm.company.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import com.grumpy.job_search_crm.company.entity.Company;
import com.grumpy.job_search_crm.company.service.CompanyService;
import com.grumpy.job_search_crm.exception.CompanyNotFoundException;
import com.grumpy.job_search_crm.exception.RecruiterEmptyNameException;
import com.grumpy.job_search_crm.exception.RecruiterNotFoundException;
import com.grumpy.job_search_crm.recruiter.entity.Recruiter;
import com.grumpy.job_search_crm.recruiter.service.RecruiterService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

import org.springframework.http.MediaType;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
public class CompanyControllerTest {
    
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetCompanies() throws Exception {
        // Implement test logic for getting companies
        mockMvc.perform(get("/api/companies"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$").isArray())
               .andExpect(jsonPath("$.length()").value(0)); // Assuming no companies exist initially

        
    }

    @Test
    void testCreateCompany() throws Exception {

        String companyJson = companyJson("Test Company");

        mockMvc.perform(post("/api/companies")
               .contentType(MediaType.APPLICATION_JSON)
               .content(companyJson))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.id").isNumber())
               .andExpect(jsonPath("$.name").value("Test Company"));
    }

    @Test
    void testCreateNullCompany() throws Exception {

        String companyJson = nullcompanyJsonNullName();

        mockMvc.perform(post("/api/companies")
               .contentType(MediaType.APPLICATION_JSON)
               .content(companyJson))
               .andExpect(status().isBadRequest());
    }

    @Test
    void testCreateWhiteSpaceCompany() throws Exception {

        String companyJson = companyJson("   ");

        mockMvc.perform(post("/api/companies")
               .contentType(MediaType.APPLICATION_JSON)
               .content(companyJson))
               .andExpect(status().isBadRequest());
    }

    private String companyJson(String name) {
        return String.format("""
            {
                "name": "%s",
                "website": "http://testcompany.com",
                "industry": "Tech",
                "location": "New York",
                "notes": "Notes"
            }    
            """, name);
    }

    private String nullcompanyJsonNullName() {
        return String.format("""
            {
                "name": null,
                "website": "http://testcompany.com",
                "industry": "Tech",
                "location": "New York",
                "notes": "Notes"
            }    
        """);
    }

}
