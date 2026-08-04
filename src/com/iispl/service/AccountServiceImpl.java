package com.iispl.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import com.iispl.model.Account;

public class AccountServiceImpl implements AccountService {

    public Map<String, Account> accountMap;

    public AccountServiceImpl() {
        accountMap = new HashMap<>();
    }

    // Add Account
    @Override
    public void addAccount(Account account) {
    	if(accountMap.containsKey(account.getAccountNumber())) {
    		System.out.println("Account already Exist");
    	}else {
    		accountMap.put(account.getAccountNumber(), account);
    		System.out.println("Account Added Successfully");
    	}  	
    }

    // Search Account
    @Override
    public Account searchAccount(String accountNumber) {
    	return accountMap.get(accountNumber);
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
    	System.out.println("Balance updated");
    	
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
    		System.out.println("-------------------------------------------------------------------------------------");
            System.out.printf("%-15s %-15s %-15s %-20s%n",
                    "ACCOUNT NO", "CUSTOMER NAME", "BALANCE", "BRANCH");
            System.out.println("-------------------------------------------------------------------------------------");

            accountMap.values().forEach(account -> 
                    System.out.printf("%-15s %-15s %-15s %-20s%n",
                    		account.getAccountNumber(),
                    		account.getCustomerName(),
                    		account.getBalance(),
                    		account.getBranch())
           );

            System.out.println("-------------------------------------------------------------------------------------");
        }
	
    }