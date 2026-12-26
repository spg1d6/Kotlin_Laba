package com.Dimonpog.Laba.repository;

import com.Dimonpog.Laba.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Поиск по email
    Optional<User> findByEmail(String email);

    // Поиск по имени или фамилии
    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName,
                                                                                 String lastName);

    // Проверка существования пользователя по email
    boolean existsByEmail(String email);

    // Пользователи с активными выдачами
    @Query("SELECT DISTINCT u FROM User u JOIN u.loans l " +
           "WHERE l.status = com.Dimonpog.Laba.entity.LoanStatus.ACTIVE")
    List<User> findUsersWithActiveLoans();
}
