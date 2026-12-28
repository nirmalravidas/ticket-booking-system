package com.nirmalravidas.ticketbookingsystem.user.error;


public enum UserErrorCode {
    EMAIL_ALREADY_EXISTS("USER_001", "Email is already registered");

    private final String code;
    private final String message;

    UserErrorCode(String code, String message){
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
