package com.iispl.model;

public class Account {

    private String accountNumber;
    private String customerName;
    private double balance;
    private String branch;

    public Account(String accountNumber, String customerName,
                   double balance, String branch) {
        this.accountNumber = accountNumber;
        this.customerName = customerName;
        this.balance = balance;
        this.branch = branch;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    @Override
    public String toString() {
        return "Account [accountNumber=" + accountNumber
                + ", customerName=" + customerName
                + ", balance=" + balance
                + ", branch=" + branch + "]";
    }
}
