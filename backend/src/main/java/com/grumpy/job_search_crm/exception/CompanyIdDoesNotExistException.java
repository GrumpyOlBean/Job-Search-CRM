package com.grumpy.job_search_crm.exception;

public class CompanyIdDoesNotExistException extends RuntimeException  {
    public CompanyIdDoesNotExistException() {
        super("Company ID cannot be null or empty");
    }
}
