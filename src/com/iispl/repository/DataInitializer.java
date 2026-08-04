package com.iispl.repository;

import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.service.AccountServiceImpl;
import com.iispl.service.ChequeServiceImpl;
import java.math.BigDecimal;

public class DataInitializer {

    public static void loadData(AccountServiceImpl accountService,
                                 ChequeServiceImpl chequeService) {

    	
    	// ---------------- ACCOUNTS ----------------
    	
    	System.out.println("-----------------------------------------------------------------");
    	System.out.printf("| %-20s | %-30s |%n", "ACCOUNT NUMBER", "RESULT");
    	System.out.println("-----------------------------------------------------------------");


    	accountService.addAccount(
    	        new Account("ACC101", "Rahul Sharma",
    	                new BigDecimal("50000"), "Kochi"));

    	accountService.addAccount(
    	        new Account("ACC102", "Anil Kumar",
    	                new BigDecimal("75000"), "Angamaly"));

    	accountService.addAccount(
    	        new Account("ACC103", "Priya Das",
    	                new BigDecimal("120000"), "Kochi"));

    	accountService.addAccount(
    	        new Account("ACC104", "Sneha Roy",
    	                new BigDecimal("45000"), "Bangalore"));

    	accountService.addAccount(
    	        new Account("ACC105", "Arjun Nair",
    	                new BigDecimal("90000"), "Angamaly"));


    	// ---------------- CHEQUES ----------------
    	
    	System.out.println("--------------------------------------------------------------");
    	System.out.printf("| %-15s | %-30s |%n", "CHEQUE NUMBER", "RESULT");
    	System.out.println("--------------------------------------------------------------");

    	chequeService.processCheque(
    	        new Cheque("CHQ101", "ACC101",
    	                new BigDecimal("25000"), "Kochi"));

    	chequeService.processCheque(
    	        new Cheque("CHQ102", "ACC102",
    	                new BigDecimal("50000"), "Angamaly"));

    	chequeService.processCheque(
    	        new Cheque("CHQ103", "ACC103",
    	                new BigDecimal("75000"), "Kochi"));

    	chequeService.processCheque(
    	        new Cheque("CHQ104", "ACC104",
    	                new BigDecimal("15000"), "Bangalore"));

    	chequeService.processCheque(
    	        new Cheque("CHQ105", "ACC105",
    	                new BigDecimal("100000"), "Angamaly"));

    	chequeService.processCheque(
    	        new Cheque("CHQ106", "ACC101",
    	                new BigDecimal("40000"), "Kochi"));
    }
}