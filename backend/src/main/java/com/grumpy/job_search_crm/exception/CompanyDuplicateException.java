package com.grumpy.job_search_crm.exception;

public class CompanyDuplicateException extends RuntimeException {

    public CompanyDuplicateException(String name) {
        super("Company already exists with name: " + name);
    }

}