package com.example.spagts_be.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCodeNum {
    USER_NOT_FOUND(4040, "User not found."),
    USER_ALREADY_EXISTS(4000, "Email already in use."),
    INVALID_USER_CREDENTIALS(4001, "Your email or password is invalid."),
    INVALID_PASSWORD(4002, "Your password is invalid."),
    TEACHER_NOT_FOUND(4041, "Teacher not found."),
    CLASS_NOT_FOUND(4042, "Class not found."),
    MODULE_NOT_FOUND(4043, "Class not found.");

    private final int errorCode;
    private final String message;
}
