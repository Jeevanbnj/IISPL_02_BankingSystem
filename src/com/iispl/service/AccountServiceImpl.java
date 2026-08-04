package com.iispl.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.iispl.model.Account;

public class AccountServiceImpl implements AccountService {

    private Map<String, Account> accountMap;

    public AccountServiceImpl() {
        accountMap = new HashMap<>();
    }

    // Add Account
    @Override
    public void addAccount(Account account) {
    	
    }

    // Search Account
    @Override
    public Account searchAccount(String accountNumber) {
    	return null;
    }

    // Update Balance
    @Override
    public void updateBalance(String accountNumber, BigDecimal newBalance) {
    	Account account = accountMap.get(accountNumber);
    	if(account == null) {
    		System.out.println("Account not found");
    		return;
    	}
    	account.setBalance(newBalance);
    	
    }	
    // Delete Account
    @Override
    public void deleteAccount(String accountNumber) {
    	if(accountMap.containsKey(accountNumber)){
    		accountMap.remove(accountNumber);
    		System.out.println("Account removed successfully");
    	}
    	else {
    		System.out.println("Account not found");
    		return;
    	}
    }

    // Display All Accounts
    @Override
    public void displayAllAccounts() {
    	if(accountMap.isEmpty()) {
    		System.out.println("No Accounts available");
    		return;
    	}
    	for(Account account : accountMap.values()) {
    		System.out.println(account);
    	}
    }
}