package com.example.user_service.util;

import com.example.user_service.exception.types.DatabaseException;
import com.example.user_service.exception.types.EmailAlreadyExistsException;
import com.example.user_service.exception.types.InvalidReferenceException;
import com.example.user_service.exception.types.RequiredFieldMissingException;
import org.springframework.dao.DataIntegrityViolationException;

public class DatabaseExceptionTranslator {

    public static RuntimeException translate(DataIntegrityViolationException ex) {
        Throwable cause = ex.getRootCause();
        if (cause != null && cause.getMessage() != null) {
            String msg = cause.getMessage();

            //DB constraints are used to identify exception type
            if (msg.contains("unique_user_email")) {
                return new EmailAlreadyExistsException("Email already exists.");
            }
            if (msg.contains("not-null constraint")) {
                return new RequiredFieldMissingException("Missing required field.");
            }
            if (msg.contains("foreign key constraint")) {
                return new InvalidReferenceException("Invalid FK reference.");
            }
        }

        return new DatabaseException("Unknown database error.");
    }
}
