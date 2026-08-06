package com.grumpy.job_search_crm.exception;


public class CompanyNotFoundException extends RuntimeException {

     public CompanyNotFoundException(Long id) {
         super("Company not found with ID: " + id);
     }
 }