package com.chanflow.common;

public class ResponseCode {
    private ResponseCode() {
    }

    public static final String SUCCESS = "00";

    public static final String USERNAME_ALREADY_EXISTS = "USR001";

    public static final String EMAIL_ALREADY_EXISTS = "USR002";

    public static final String BUSINESS_ERROR = "99";

    public static final String INTERNAL_SERVER_ERROR = "500";

    public static final String USER_NOT_FOUND = "USR003";
    public static final String INVALID_PASSWORD = "USR004";
    public static final String ACCOUNT_CREATED = "ACC001";
    public static final String ACCOUNT_NOT_FOUND = "ACC002";
    public static final String INSUFFICIENT_BALANCE = "ACC003";
    public static final String FAILED = "TF002";
    public static final String VALIDATION_ERROR = "400";
}
