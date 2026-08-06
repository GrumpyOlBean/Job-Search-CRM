package com.grumpy.job_search_crm.exception;

public class RecruiterEmptyNameException extends RuntimeException {

    public RecruiterEmptyNameException() {
        super("Recruiter name cannot be null or empty");
    }
    
}
