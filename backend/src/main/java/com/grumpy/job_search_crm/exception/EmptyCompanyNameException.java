package com.grumpy.job_search_crm.exception;

public class EmptyCompanyNameException extends RuntimeException {

    public EmptyCompanyNameException() {
        super("Company name cannot be null or empty");
    }

}
