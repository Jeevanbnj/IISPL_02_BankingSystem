package com.iispl.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import com.iispl.model.Cheque;

public class ChequeServiceImpl implements ChequeService {

    private AccountServiceImpl accountService;
    private Set<String> processedChequeNumbers;
    private TreeSet<Cheque> chequeSet;
    private Map<String, Integer> branchProcessingCount;

    public ChequeServiceImpl(AccountServiceImpl accountService) {

        this.accountService = accountService;
        processedChequeNumbers = new HashSet<>();

        

        // Add lambda expression in the constructor
        chequeSet = new TreeSet<>();
        
        
        
        
        

        branchProcessingCount = new HashMap<>();
    }

    // Process Cheque
    @Override
    public void processCheque(Cheque cheque) {

        // 1. Validate account


        // 2. Check duplicate cheque number


        // 3. Add cheque to TreeSet

        // 4. Add cheque number to HashSet

        // 5. Update branch count


        System.out.println("Cheque processed successfully.");
    }

    // Display cheques in priority order
    @Override
    public void displayCheques() {

    }

    // Remove processed cheque
    @Override
    public void removeProcessedCheque(String chequeNumber) {
        
    }

    // Branch-wise report
    @Override
    public void displayBranchReport() {

    }
}