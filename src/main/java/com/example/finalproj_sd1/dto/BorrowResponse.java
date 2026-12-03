package com.example.finalproj_sd1.dto;

public record BorrowResponse(
        Long id,
        Long bookId,
        String accessionCode,
        String bookTitle,
        String borrowerName,
        String libraryId,
        String borrowDate,
        String dueDate,
        String status
) { }