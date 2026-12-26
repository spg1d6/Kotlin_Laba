package com.Dimonpog.Laba.repository;

import com.Dimonpog.Laba.entity.Loan;
import com.Dimonpog.Laba.entity.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {

    // Выдачи пользователя
    List<Loan> findByUserId(Long userId);

    // Выдачи пользователя с нужным статусом
    List<Loan> findByUserIdAndStatus(Long userId, LoanStatus status);

    // Выдачи книги
    List<Loan> findByBookId(Long bookId);

    // Просроченные выдачи
    @Query("SELECT l FROM Loan l WHERE l.dueDate < :currentDate " +
           "AND l.status = com.Dimonpog.Laba.entity.LoanStatus.ACTIVE")
    List<Loan> findOverdueLoans(@Param("currentDate") LocalDateTime currentDate);

    // Выдачи по статусу
    List<Loan> findByStatus(LoanStatus status);

    // Активная выдача книги конкретному пользователю
    @Query("SELECT l FROM Loan l WHERE l.book.id = :bookId AND l.user.id = :userId " +
           "AND l.status = com.Dimonpog.Laba.entity.LoanStatus.ACTIVE")
    Optional<Loan> findActiveLoanByBookAndUser(@Param("bookId") Long bookId,
                                               @Param("userId") Long userId);
}
