package com.demo.books.repository;

import com.demo.books.entity.Books;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface BooksRepository extends JpaRepository<Books, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from Books b where b.id =:bookId")
    Optional<Books> findByBookIdAndLock(Long bookId);
}
