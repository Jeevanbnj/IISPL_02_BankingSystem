package com.iispl.model;

import java.math.BigDecimal;

public class Account {

    private String accountNumber;
    private String customerName;
    private BigDecimal balance;
    private String branch;

    public Account(String accountNumber, String customerName, BigDecimal balance, String branch) {
		super();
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


    public BigDecimal getBalance() {
		return balance;
	}

	public void setBalance(BigDecimal balance) {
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
