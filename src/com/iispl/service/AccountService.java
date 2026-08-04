package com.iispl.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.iispl.model.Account;

public class AccountService {

    private Map<String, Account> accountMap;

    public AccountService() {
        accountMap = new HashMap<>();
    }

    // Add Account
    public void addAccount(Account account) {
    	
    }

    // Search Account
    public Account searchAccount(String accountNumber) {
    	return null;
    }

    // Update Balance
    public void updateBalance(String accountNumber, BigDecimal newBalance) {
        
    }

    // Delete Account
    public void deleteAccount(String accountNumber) {

    }

    // Display All Accounts
    public void displayAllAccounts() {

    }
}