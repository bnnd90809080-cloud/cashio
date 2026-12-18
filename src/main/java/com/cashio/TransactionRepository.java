package com.cashio.wallet;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository
        extends JpaRepository<TransactionRecord, Long> {

    List<TransactionRecord> findByFromUserIdOrToUserIdOrderByCreatedAtDesc(
        Long fromUserId, Long toUserId);
}