package com.iispl.model;

import java.math.BigDecimal;

public class Cheque {

    private String chequeNumber;
    private String accountNumber;
    private BigDecimal amount;
    private String branch;


    public Cheque(String chequeNumber, String accountNumber, BigDecimal amount, String branch) {
		super();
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
    

    public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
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