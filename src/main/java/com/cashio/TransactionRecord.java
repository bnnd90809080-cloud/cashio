package com.cashio.wallet;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class TransactionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long fromUserId;
    private Long toUserId;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    private String type;
    private String status = "COMPLETED";
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public Long getFromUserId() { return fromUserId; }
    public void setFromUserId(Long v) { fromUserId = v; }
    public Long getToUserId() { return toUserId; }
    public void setToUserId(Long v) { toUserId = v; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal v) { amount = v; }
    public String getType() { return type; }
    public void setType(String v) { type = v; }
    public String getStatus() { return status; }
    public void setStatus(String v) { status = v; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}