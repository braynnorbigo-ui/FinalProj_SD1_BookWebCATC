package com.example.finalproj_sd1.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "borrow_log")
public class BorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "book_id", nullable = false)
    private LibraryBook book;

    @Column(name = "borrower_name", nullable = false)
    private String borrowerName;

    @Column(name = "library_id", nullable = false)
    private String libraryId;

    @Column(name = "borrow_date", nullable = false)
    private LocalDate borrowDate;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @Column(name = "returned_at")
    private LocalDateTime returnedAt; // null = hindi pa naibabalik

    protected BorrowRecord() { }

    public BorrowRecord(LibraryBook book, String borrowerName, String libraryId,
                        LocalDate borrowDate, LocalDate dueDate) {
        this.book = book;
        this.borrowerName = borrowerName;
        this.libraryId = libraryId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Long getId() { return id; }
    public LibraryBook getBook() { return book; }
    public String getBorrowerName() { return borrowerName; }
    public String getLibraryId() { return libraryId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDateTime getReturnedAt() { return returnedAt; }

    public void markReturned() {
        this.returnedAt = LocalDateTime.now();
    }
}