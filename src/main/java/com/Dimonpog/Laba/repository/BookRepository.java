package com.Dimonpog.Laba.repository;

import com.Dimonpog.Laba.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Поиск по названию (частичное совпадение, без учёта регистра)
    List<Book> findByTitleContainingIgnoreCase(String title);

    // Поиск по ISBN
    Optional<Book> findByIsbn(String isbn);

    // Поиск по автору
    List<Book> findByAuthorId(Long authorId);

    // Поиск по категории
    List<Book> findByCategoryId(Long categoryId);

    // Поиск доступных книг
    List<Book> findByAvailableCopiesGreaterThan(Integer copies);

    // Кастомный запрос для поиска по названию и фамилии автора
    @Query("SELECT b FROM Book b WHERE b.title LIKE %:title% AND b.author.lastName = :authorLastName")
    List<Book> findByTitleAndAuthor(@Param("title") String title,
                                    @Param("authorLastName") String authorLastName);

    // Книги с просроченными выдачами
    // (запрос строится от Loan, т.к. в Book нет поля loans)
    @Query("SELECT DISTINCT l.book FROM Loan l " +
           "WHERE l.dueDate < CURRENT_TIMESTAMP " +
           "AND l.status = com.Dimonpog.Laba.entity.LoanStatus.ACTIVE")
    List<Book> findOverdueBooks();
}
