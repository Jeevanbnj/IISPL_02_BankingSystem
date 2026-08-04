package com.iispl.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import com.iispl.model.Account;
import com.iispl.model.Cheque;

public class ChequeServiceImpl implements ChequeService {

    private AccountServiceImpl accountService;
    private Set<String> processedChequeNumbers;
    private TreeSet<Cheque> chequeSet;
    private Map<String, Integer> branchProcessingCount;

    public ChequeServiceImpl(AccountServiceImpl accountService) {

        this.accountService = accountService;
        processedChequeNumbers = new HashSet<>();

        // Added lambda expression
        chequeSet = new TreeSet<Cheque>((c1, c2) -> {

        	if (!c1.getAmount().equals(c2.getAmount())) {
        		return c2.getAmount().compareTo(c1.getAmount());
        	}
        	return c1.getChequeNumber().compareTo(c2.getChequeNumber());
        });
        
       
        branchProcessingCount = new HashMap<>();
    }

    // Process Cheque
    @Override
    public void processCheque(Cheque cheque) {

        // 1. Validate account
    	
    	Account account = accountService.searchAccount(cheque.getAccountNumber());
    	if(account == null) {
    		System.out.println("Account is not Found");
    		return;
    	}
    	
        // 2. Check duplicate cheque number
    	
    	if(processedChequeNumbers.contains(cheque.getChequeNumber())) {
    		System.out.println("Error : Duplicate Account Found");
    	}

        // 3. Add cheque to TreeSet
    	
    	chequeSet.add(cheque);

        // 4. Add cheque number to HashSet
    	
    	processedChequeNumbers.add(cheque.getChequeNumber());
   

        // 5. Update branch count
    	String branch = cheque.getBranch();
    	if(branchProcessingCount.containsKey(branch)) {
    		int count = branchProcessingCount.get(branch);
    		
    		branchProcessingCount.put(branch, count + 1);
    	}else {
    		branchProcessingCount.put(branch, 1);
    	}


        System.out.println("Cheque processed successfully.");
    }

    // Display cheques in priority order
    @Override
    public void displayCheques() {

        if (chequeSet.isEmpty()) {
            System.out.println("No cheques available.");
            return;
        }

        System.out.println("-------------------------------------------------------------------------------------");
        System.out.printf("%-15s %-15s %-15s %-20s%n",
                "CHEQUE NO", "ACCOUNT NO", "AMOUNT", "BRANCH");
        System.out.println("-------------------------------------------------------------------------------------");

        chequeSet.forEach(cheque ->
                System.out.printf("%-15s %-15s %-15s %-20s%n",
                        cheque.getChequeNumber(),
                        cheque.getAccountNumber(),
                        cheque.getAmount(),
                        cheque.getBranch())
        );

        System.out.println("-------------------------------------------------------------------------------------");
    }

    // Remove processed cheque
    @Override
    public void removeProcessedCheque(String chequeNumber) {
    	Cheque foundCheque = null;

        for (Cheque cheque : chequeSet) {

            if (cheque.getChequeNumber().equals(chequeNumber)) {
                foundCheque = cheque;
                break;
            }
        }

        if (foundCheque == null) {
            System.out.println("Cheque number not found");
        }

        chequeSet.remove(foundCheque);
        System.out.println("Cheque removed from processed cheques list");
    }

    // Branch-wise report
    @Override
    public void displayBranchReport() {
    	 if (branchProcessingCount.isEmpty()) {
             System.out.println("No branch processing data.");
             return;
         }

         System.out.println("\nBranch-wise Processing Report");

         for (Map.Entry<String, Integer> entry : branchProcessingCount.entrySet()) {

             System.out.println(entry.getKey() + " : " + entry.getValue());
         }
    }
}