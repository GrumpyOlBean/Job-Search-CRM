package com.grumpy.job_search_crm.exception;

public class RecruiterNotPartOfCompanyException extends RuntimeException {
    public RecruiterNotPartOfCompanyException(Long recruiterId, Long companyId) {
        super("Recruiter with ID: " + recruiterId + " is not part of Company with ID: " + companyId);
    }
}
