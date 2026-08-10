package com.grumpy.job_search_crm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.servlet.http.HttpServletRequest;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

        /* Company Exceptions
         *
         */
        @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatch(
                MethodArgumentTypeMismatchException ex,
                HttpServletRequest request
        ) {
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        400,
                        "Invalid Request",
                        "Invalid value for parameter '" + ex.getName() + "': " + ex.getValue(),
                        request.getRequestURI()
                );
                
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(errorResponse);
                }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponse> handleValidationExceptions(
                MethodArgumentNotValidException ex,
                HttpServletRequest request){

                String message = ex.getBindingResult().getFieldErrors().stream()
        .               map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                        .collect(Collectors.joining("; "));
                
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        400,
                        "Validation Error",
                        message,
                        request.getRequestURI()
                );

                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(errorResponse);
                }

        @ExceptionHandler(CompanyNotFoundException.class)
        public ResponseEntity<ErrorResponse> handleCompanyNotFound(
                CompanyNotFoundException ex, 
                HttpServletRequest request
        ) {

                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        404,
                        "Company Not Found",
                        ex.getMessage(),
                        request.getRequestURI()
                );

                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(errorResponse);
        }

        @ExceptionHandler(CompanyDuplicateException.class)
        public ResponseEntity<ErrorResponse> handleDuplicateCompany(
                CompanyDuplicateException ex,
                HttpServletRequest request
        ) {
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        409,
                        "Duplicate Company",
                        ex.getMessage(),
                        request.getRequestURI()
                );

                return ResponseEntity
                        .status(HttpStatus.CONFLICT)
                        .body(errorResponse);
        }

        @ExceptionHandler(CompanyIdDoesNotExistException.class)
        public ResponseEntity<ErrorResponse> handleCompanyIdDoesNotExist(
                CompanyIdDoesNotExistException ex,
                HttpServletRequest request
        ) {
                        ErrorResponse errorResponse = new ErrorResponse(
                                LocalDateTime.now(),
                                400,
                                "Company ID Does Not Exist",
                                ex.getMessage(),
                                request.getRequestURI()
                        );
                
                        return ResponseEntity
                                .status(HttpStatus.BAD_REQUEST)
                                .body(errorResponse);
        }


        /* Recruiter Exceptions 
         *
         */
        @ExceptionHandler(RecruiterEmptyNameException.class)
        public ResponseEntity<ErrorResponse> handleRecruiterEmptyName(
                RecruiterEmptyNameException ex,
                HttpServletRequest request
        ) {
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        400,
                        "Recruiter Name is Required",
                        ex.getMessage(),
                        request.getRequestURI()
                );

                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(errorResponse);
        }

        @ExceptionHandler(RecruiterNotFoundException.class)
        public ResponseEntity<ErrorResponse> handleRecruiterNotFound(
                RecruiterNotFoundException ex,
                HttpServletRequest request
        ) {
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        404,
                        "Recruiter Not Found",
                        ex.getMessage(),
                        request.getRequestURI()
                );

                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(errorResponse);
        }

        @ExceptionHandler(RecruiterAlreadyExistsException.class)
        public ResponseEntity<ErrorResponse> handleRecruiterAlreadyExists(
                RecruiterAlreadyExistsException ex,
                HttpServletRequest request
        ) {
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        409,
                        "Recruiter Already Exists",
                        ex.getMessage(),
                        request.getRequestURI()
                );
                return ResponseEntity
                        .status(HttpStatus.CONFLICT)
                        .body(errorResponse);
        }

        @ExceptionHandler(RecruiterNotPartOfCompanyException.class)
        public ResponseEntity<ErrorResponse> handleRecruiterNotPartOfCompany(
                RecruiterNotPartOfCompanyException ex,
                HttpServletRequest request
        ) {
                ErrorResponse errorResponse = new ErrorResponse(
                        LocalDateTime.now(),
                        409,
                        "Recruiter Not Part of Company",
                        ex.getMessage(),
                        request.getRequestURI()
                );
                return ResponseEntity
                        .status(HttpStatus.CONFLICT)
                        .body(errorResponse);
        }
}