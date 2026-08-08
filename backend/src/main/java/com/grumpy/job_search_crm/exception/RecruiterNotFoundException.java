package com.grumpy.job_search_crm.exception;

public class RecruiterNotFoundException extends RuntimeException {
    public RecruiterNotFoundException(Long id) {
        super("Recruiter not found with ID: " + id);
    }
}
