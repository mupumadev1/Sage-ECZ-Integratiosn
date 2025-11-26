package com.sageeczservice.entity.mysql_entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.Objects;
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SESLogs {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "id")
    private int id;
    @Basic
    @Column(name = "description")
    private String description;
    @Basic
    @Column(name = "amount")
    private Double amount;
    @Basic
    @Column(name = "general_ledger_account")
    private String generalLedgerAccount;

    @Basic
    @Column(name = "ip_address")
    private String ipAddress;
    @Basic
    @Column(name = "payment_method")
    private String paymentMethod;
    @Basic
    @Column(name = "timestamp")
    private Timestamp timestamp;
    @Basic
    @Column(name = "transaction_date")
    private Date transactionDate;
    @Basic
    @Column(name = "transaction_reference")
    private String transactionReference;
    @Basic
    @Column(name = "user_id")
    private String userId;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getGeneralLedgerAccount() {
        return generalLedgerAccount;
    }

    public void setGeneralLedgerAccount(String generalLedgerAccount) {
        this.generalLedgerAccount = generalLedgerAccount;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SESLogs sesLogs = (SESLogs) o;
        return id == sesLogs.id && Objects.equals(description, sesLogs.description) && Objects.equals(amount, sesLogs.amount) && Objects.equals(generalLedgerAccount, sesLogs.generalLedgerAccount) && Objects.equals(ipAddress, sesLogs.ipAddress) && Objects.equals(paymentMethod, sesLogs.paymentMethod) && Objects.equals(timestamp, sesLogs.timestamp) && Objects.equals(transactionDate, sesLogs.transactionDate) && Objects.equals(transactionReference, sesLogs.transactionReference) && Objects.equals(userId, sesLogs.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, description, amount, generalLedgerAccount, ipAddress, paymentMethod, timestamp, transactionDate, transactionReference, userId);
    }
}
