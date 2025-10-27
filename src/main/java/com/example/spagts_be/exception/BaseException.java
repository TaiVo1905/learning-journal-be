package com.example.spagts_be.exception;


import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class BaseException extends RuntimeException {
    private final int errorCode;
    private final HttpStatus httpStatus;


    public BaseException(ErrorCodeNum errorCodeNum, HttpStatus httpStatus) {
        super(errorCodeNum.getMessage());
        this.errorCode = errorCodeNum.getErrorCode();
        this.httpStatus = httpStatus;
    }
}
