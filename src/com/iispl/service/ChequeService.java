package com.iispl.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import com.iispl.model.Cheque;

public class ChequeService {

    private AccountService accountService;
    private Set<String> processedChequeNumbers;
    private TreeSet<Cheque> chequeSet;
    private Map<String, Integer> branchProcessingCount;

    public ChequeService(AccountService accountService) {

        this.accountService = accountService;
        processedChequeNumbers = new HashSet<>();
        
        
        

        // Add lambda expression in the constructor
        chequeSet = new TreeSet<>();
        
        
        
        
        

        branchProcessingCount = new HashMap<>();
    }

    public void processCheque(Cheque cheque) {

        // 1. Validate account


        // 2. Check duplicate cheque number


        // 3. Add cheque to TreeSet

        // 4. Add cheque number to HashSet

        // 5. Update branch count


        System.out.println("Cheque processed successfully.");
    }

    // Display cheques in priority order
    public void displayCheques() {

    }

    // Remove processed cheque
    public void removeProcessedCheque(String chequeNumber) {
        
    }

    // Branch-wise report
    public void displayBranchReport() {

    }
}