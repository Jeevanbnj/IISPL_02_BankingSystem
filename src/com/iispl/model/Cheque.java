package com.iispl.model;

public class Cheque {

    private String chequeNumber;
    private String accountNumber;
    private double amount;
    private String branch;

    public Cheque(String chequeNumber, String accountNumber,
                   double amount, String branch) {
        this.chequeNumber = chequeNumber;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.branch = branch;
    }

    public String getChequeNumber() {
        return chequeNumber;
    }

    public void setChequeNumber(String chequeNumber) {
        this.chequeNumber = chequeNumber;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "Cheque [chequeNumber=" + chequeNumber
                + ", accountNumber=" + accountNumber
                + ", amount=" + amount
                + ", branch=" + branch + "]";
    }
}