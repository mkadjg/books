package com.demo.books.repository;

import com.demo.books.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TransactionsRepository extends JpaRepository<Transactions, Long> {
    @Query("select t from Transactions t where t.users.id =:userId")
    List<Transactions> findByUserId(Long userId);
}
