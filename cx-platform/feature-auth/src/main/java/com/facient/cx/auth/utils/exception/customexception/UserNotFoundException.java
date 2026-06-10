package com.facient.cx.auth.utils.exception.customexception;


import com.facient.cx.auth.utils.constants.AppConstants;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String msg) {
        super(AppConstants.USER_NOT_FOUND + msg);
    }
}
