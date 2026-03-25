package com.jpmc.midascore.entity;

import jakarta.persistence.*;
import com.jpmc.midascore.foundation.Transaction;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Data
public class TransactionRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String senderId;
    private String recipientId;
    private BigDecimal amount;

    @ManyToOne
    private UserRecord sender;

    @ManyToOne
    private UserRecord recipient;

    // Constructor from Transaction
    public TransactionRecord(Transaction t, UserRecord sender, UserRecord recipient) {
        this.senderId = t.getSenderId();
        this.recipientId = t.getRecipientId();
        this.amount = t.getAmount();
        this.sender = sender;
        this.recipient = recipient;
    }
}
