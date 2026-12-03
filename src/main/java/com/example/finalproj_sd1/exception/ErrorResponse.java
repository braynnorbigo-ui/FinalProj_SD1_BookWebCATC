package com.example.finalproj_sd1.exception;

public record ErrorResponse(
        int status,
        String error,
        String message,
        String path
) { }