package com.example.finalproj_sd1.repository;

import com.example.finalproj_sd1.entity.LibraryBook;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LibraryBookRepository extends JpaRepository<LibraryBook, Long> {

    boolean existsByAccessionCode(String accessionCode);

    boolean existsByAccessionCodeIgnoreCase(String accessionCode);

    Optional<LibraryBook> findByAccessionCodeIgnoreCase(String accessionCode);

    List<LibraryBook> findByCategoryIgnoreCase(String category);

    List<LibraryBook> findByStatus(String status);

    List<LibraryBook> findByStatusIgnoreCase(String status);

    List<LibraryBook> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrAccessionCodeContainingIgnoreCase(
            String title, String author, String accessionCode
    );
}