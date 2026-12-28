package com.nirmalravidas.ticketbookingsystem.user.exception;

import com.nirmalravidas.ticketbookingsystem.user.error.UserErrorCode;

public class EmailAlreadyExistsException extends RuntimeException{
    private final UserErrorCode errorCode;

    public EmailAlreadyExistsException(UserErrorCode errorCode){
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public UserErrorCode getErrorCode() {
        return errorCode;
    }
}
