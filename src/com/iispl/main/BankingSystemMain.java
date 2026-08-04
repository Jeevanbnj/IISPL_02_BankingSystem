package com.iispl.main;

import java.math.BigDecimal;
import java.util.Scanner;

import com.iispl.exception.AccountNotFoundException;
import com.iispl.exception.DuplicateAccountException;
import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.DataInitializer;
import com.iispl.repository.NewChequesRepo;
import com.iispl.service.AccountServiceImpl;
import com.iispl.service.ChequeServiceImpl;

public class BankingSystemMain {

	public static Scanner scanner = new Scanner(System.in);
	public static AccountServiceImpl accountService = new AccountServiceImpl();
	public static ChequeServiceImpl chequeService = new ChequeServiceImpl(accountService);

	
	
	public static void main(String[] args) {
		DataInitializer.loadData(accountService, chequeService);
		NewChequesRepo.loadCheques();
        // Add code
        
        int choice;

        do {

            System.out.println("\n===== CTS BANKING SYSTEM =====");
            System.out.println("1. Add Account");
            System.out.println("2. Search Account");
            System.out.println("3. Update Balance");
            System.out.println("4. Delete Account");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Process Cheque");
            System.out.println("7. Display Cheques");
            System.out.println("8. Remove Processed Cheque");
            System.out.println("9. Branch-wise Processing Report");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            String chequeNumber;
            String accountNumber = null;
            switch (choice) {

            case 1:
    
            	try {
            		addAccount();
            	}
            	catch (DuplicateAccountException e) {
            		System.out.println(e.getMessage());
				}
                break;

            case 2:
            	try {
            		searchAccount();
            	}
            	catch (AccountNotFoundException e) {
            		System.out.println(e.getMessage());
            	}
            	break;
            	
            case 3:
            	try {           
            		updateBalance();
            	}
            	catch (AccountNotFoundException e) {
            		System.out.println(e.getMessage());
            	}
                break;

            case 4:
            	System.out.println("Enter Account Number");
            	accountNumber = scanner.nextLine();
            	accountService.deleteAccount(accountNumber);
                break;

            case 5:
            	accountService.displayAllAccounts();
            	break;

            case 6:
            	
            	System.out.println("--------------------------------------------------------------");
            	System.out.printf("| %-15s | %-30s |%n", "CHEQUE NUMBER", "RESULT");
            	System.out.println("--------------------------------------------------------------");
            	
            	for(Cheque cheque : NewChequesRepo.chequeSet) {
            		
            		chequeService.processCheque(cheque);
            		
            	}

    
                
                break;

            case 7:
            	
            	chequeService.displayCheques();

                break;

            case 8:

            	 System.out.print("Enter Cheque Number to remove: ");

                 chequeNumber = scanner.nextLine();

                 chequeService.removeProcessedCheque(chequeNumber);
            	
                break;

            case 9:

                chequeService.displayBranchReport();

                break;

            case 0:

                System.out.println("Thank you.");

                break;

            default:

                System.out.println("Invalid choice.");
            }

        } while (choice != 0);

        scanner.close();
        
	}
	
	
	public static void addAccount() throws DuplicateAccountException {
		
		
		System.out.println("Enter the Account Number:");
    	String accountNumber = scanner.nextLine();
    	if(accountService.accountMap.containsKey(accountNumber)) {
    		throw new DuplicateAccountException();
    	}
    	System.out.println("Enter the Customer Name:");
    	String customerName = scanner.nextLine();
    	System.out.println("Enter the Balance:");
    	BigDecimal balance = scanner.nextBigDecimal();
    	scanner.nextLine();
    	System.out.println("Enter the Branch:");
    	String branch = scanner.nextLine();
    	Account account = new Account(accountNumber,customerName,balance,branch);
    	accountService.addAccount(account);
		
	}
	
	public static void searchAccount() throws AccountNotFoundException {
		System.out.println("Enter the account Number:");
    	String accountNumber = scanner.nextLine();
    	Account foundAccount = accountService.searchAccount(accountNumber);
    	if(foundAccount!=null) {
    		System.out.println(foundAccount);
    	}else {
    		throw new AccountNotFoundException();
    	}
	}
	
	public static void updateBalance() throws AccountNotFoundException {
		System.out.println("Enter Account Number");
    	String accountNumber = scanner.nextLine();
    	Account account = accountService.searchAccount(accountNumber);
    	if (account == null) {
    		throw new AccountNotFoundException();
    	}
    	System.out.println("Enter the updated balance");
    	BigDecimal newBalance = scanner.nextBigDecimal();
    	accountService.updateBalance(accountNumber,newBalance);   
	}
}
