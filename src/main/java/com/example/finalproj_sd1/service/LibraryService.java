package com.example.finalproj_sd1.service;

import com.example.finalproj_sd1.dto.BookRequest;
import com.example.finalproj_sd1.dto.BookResponse;
import com.example.finalproj_sd1.dto.BorrowRequest;
import com.example.finalproj_sd1.dto.BorrowResponse;
import com.example.finalproj_sd1.entity.BorrowRecord;
import com.example.finalproj_sd1.entity.LibraryBook;
import com.example.finalproj_sd1.exception.DuplicateResourceException;
import com.example.finalproj_sd1.exception.ResourceNotFoundException;
import com.example.finalproj_sd1.repository.BorrowRecordRepository;
import com.example.finalproj_sd1.repository.LibraryBookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LibraryService {

    private final LibraryBookRepository bookRepository;
    private final BorrowRecordRepository borrowRepository;

    public LibraryService(LibraryBookRepository bookRepository,
                          BorrowRecordRepository borrowRepository) {
        this.bookRepository = bookRepository;
        this.borrowRepository = borrowRepository;
    }

    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks(String category) {
        List<LibraryBook> books = (category != null && !category.isBlank())
                ? bookRepository.findByCategoryIgnoreCase(category.trim())
                : bookRepository.findAll();

        return books.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {
        LibraryBook book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        return toResponse(book);
    }

    @Transactional
    public BookResponse createBook(BookRequest req) {
        String normalizedCode = req.accessionCode().trim();
        if (bookRepository.existsByAccessionCodeIgnoreCase(normalizedCode)) {
            throw new DuplicateResourceException("Duplicate accession code: " + normalizedCode);
        }

        String normalizedStatus = req.status().trim().toUpperCase();
        LibraryBook saved = bookRepository.save(new LibraryBook(
                normalizedCode,
                req.title().trim(),
                req.author().trim(),
                req.category().trim(),
                normalizedStatus
        ));
        return toResponse(saved);
    }

    @Transactional
    public BookResponse updateBook(Long id, BookRequest req) {
        LibraryBook existing = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        String normalizedCode = req.accessionCode().trim();
        bookRepository.findByAccessionCodeIgnoreCase(normalizedCode)
                .filter(other -> !other.getId().equals(id))
                .ifPresent(other -> {
                    throw new DuplicateResourceException("Duplicate accession code: " + normalizedCode);
                });

        existing.setAccessionCode(normalizedCode);
        existing.setTitle(req.title().trim());
        existing.setAuthor(req.author().trim());
        existing.setCategory(req.category().trim());
        existing.setStatus(req.status().trim().toUpperCase());

        return toResponse(bookRepository.save(existing));
    }

    @Transactional
    public void deleteBook(Long id) {
        LibraryBook existing = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
        bookRepository.delete(existing);
    }

    @Transactional
    public BorrowResponse borrowBook(BorrowRequest req) {
        LibraryBook book = bookRepository.findById(req.bookId())
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + req.bookId()));

        if (book.getStatus() == null || !"AVAILABLE".equalsIgnoreCase(book.getStatus().trim())) {
            throw new IllegalStateException("Book is already checked out");
        }
        if (req.dueDate().isBefore(req.borrowDate())) {
            throw new IllegalArgumentException("Date of return cannot be before date borrowed");
        }

        book.setStatus("CHECKED OUT");
        bookRepository.save(book);

        BorrowRecord saved = borrowRepository.save(new BorrowRecord(
                book,
                req.borrowerName().trim(),
                req.libraryId().trim(),
                req.borrowDate(),
                req.dueDate()
        ));
        return toBorrowResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<BorrowResponse> getBorrowRecords() {
        return borrowRepository.findAllByOrderByIdDesc().stream()
                .map(this::toBorrowResponse)
                .toList();
    }

    @Transactional
    public BookResponse markReturned(Long id) {
        LibraryBook book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));

        borrowRepository.findByBook_IdAndReturnedAtIsNull(id)
                .ifPresent(BorrowRecord::markReturned);

        book.setStatus("AVAILABLE");
        return toResponse(bookRepository.save(book));
    }

    private BookResponse toResponse(LibraryBook b) {
        return new BookResponse(
                b.getId(),
                b.getAccessionCode(),
                b.getTitle(),
                b.getAuthor(),
                b.getCategory(),
                b.getStatus()
        );
    }

    private BorrowResponse toBorrowResponse(BorrowRecord r) {
        return new BorrowResponse(
                r.getId(),
                r.getBook().getId(),
                r.getBook().getAccessionCode(),
                r.getBook().getTitle(),
                r.getBorrowerName(),
                r.getLibraryId(),
                r.getBorrowDate().toString(),
                r.getDueDate().toString(),
                r.getReturnedAt() == null ? "CHECKED OUT" : "RETURNED"
        );
    }
}