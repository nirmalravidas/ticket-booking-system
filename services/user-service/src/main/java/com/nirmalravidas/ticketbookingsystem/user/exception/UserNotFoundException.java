package com.nirmalravidas.ticketbookingsystem.user.exception;

import com.nirmalravidas.ticketbookingsystem.user.error.UserErrorCode;

public class UserNotFoundException extends RuntimeException{

    private final UserErrorCode errorCode;

    public UserNotFoundException(UserErrorCode errorCode){
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public UserErrorCode getErrorCode() {
        return errorCode;
    }
}
