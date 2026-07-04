package com.chanflow.repository;

import com.chanflow.model.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    List<Transaction>findByAccountAccountNumberOrderByTransactionDateDesc(String accountNumber);

    @Query(value = "SELECT t.* FROM transactions t INNER JOIN accounts a ON t.account_id = a.id WHERE a.account_number = :accountNumber ORDER BY t.transaction_date DESC",
            countQuery = "SELECT COUNT(*) FROM transactions t INNER JOIN accounts a ON t.account_id = a.id WHERE a.account_number = :accountNumber",
            nativeQuery = true)
    Page<Transaction> findHistoryNative(
            @Param("accountNumber") String accountNumber,
            Pageable pageable);
}
