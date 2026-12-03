package com.example.finalproj_sd1.repository;

import com.example.finalproj_sd1.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {

    Optional<BorrowRecord> findByBook_IdAndReturnedAtIsNull(Long bookId);

    List<BorrowRecord> findAllByOrderByIdDesc();
}