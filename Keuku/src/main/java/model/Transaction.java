package model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {
    private UUID tid;
    private UUID uid;
    private String type; // "income" atau "expense"
    private double amount;
    private String category;
    private String description;
    private LocalDateTime transactionDate;

    public Transaction() {
        this.tid = UUID.randomUUID();
        this.transactionDate = LocalDateTime.now();
    }

    public Transaction(UUID tid, UUID uid, String type, double amount, String category, String description, LocalDateTime transactionDate) {
        this.tid = tid;
        this.uid = uid;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.transactionDate = transactionDate;
    }

    public UUID getTid() {
        return tid;
    }

    public void setTid(UUID tid) {
        this.tid = tid;
    }

    public UUID getUid() {
        return uid;
    }

    public void setUid(UUID uid) {
        this.uid = uid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }
}