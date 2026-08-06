package com.grumpy.job_search_crm.exception;

public class RecruiterAlreadyExistsException extends RuntimeException {
    public RecruiterAlreadyExistsException(String message) {
        super("Recruiter already exists: " + message);
    }
}
