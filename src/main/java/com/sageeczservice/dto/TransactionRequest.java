package com.sageeczservice.dto;


import java.sql.Date;

public class TransactionRequest {
    private String financial_institution;
    private String general_ledger_account;
    private Date transaction_date;
    private String transaction_reference;
    private String user_id;
    private String description;
    private String payment_method;
    private double amount;

    public String getFinancial_institution() {
        return financial_institution;
    }

    public void setFinancial_institution(String financial_institution) {
        this.financial_institution = financial_institution;
    }

    public String getGeneral_ledger_account() {
        return general_ledger_account;
    }

    public void setGeneral_ledger_account(String general_ledger_account) {
        this.general_ledger_account = general_ledger_account;
    }

    public Date getTransaction_date() {
        return transaction_date;
    }

    public void setTransaction_date(Date transaction_date) {
        this.transaction_date = transaction_date;
    }

    public String getTransaction_reference() {
        return transaction_reference;
    }

    public void setTransaction_reference(String transaction_reference) {
        this.transaction_reference = transaction_reference;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(String payment_method) {
        this.payment_method = payment_method;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
