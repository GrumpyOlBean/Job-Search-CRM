package com.grumpy.job_search_crm.exception;

public class CompanyEmptyNameException extends RuntimeException {

    public CompanyEmptyNameException() {
        super("Company name cannot be null or empty");
    }

}
