package com.example.finalproj_sd1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record BorrowRequest(
        @NotNull(message = "Book is required")
        Long bookId,

        @NotBlank(message = "Borrower name is required")
        String borrowerName,

        @NotBlank(message = "Library card ID is required")
        String libraryId,

        @NotNull(message = "Date borrowed is required")
        LocalDate borrowDate,

        @NotNull(message = "Date of return is required")
        LocalDate dueDate
) { }