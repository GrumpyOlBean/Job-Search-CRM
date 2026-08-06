package com.grumpy.job_search_crm.exception;

public class DuplicateCompanyException extends RuntimeException {

    public DuplicateCompanyException(String name) {
        super("Company already exists with name: " + name);
    }

}