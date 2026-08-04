package com.iispl.main;

import java.math.BigDecimal;
import java.util.Scanner;

import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.DataInitializer;
import com.iispl.service.AccountServiceImpl;
import com.iispl.service.ChequeServiceImpl;

public class BankingSystemMain {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        AccountServiceImpl accountService = new AccountServiceImpl();
        ChequeServiceImpl chequeService = new ChequeServiceImpl(accountService);
        
        DataInitializer.loadData(accountService, chequeService);
        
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
            
            String accountNumber = null;
            
            switch (choice) {

            case 1:

               
                break;

            case 2:


                break;

            case 3:
            	System.out.println("Enter Account Number");
            	accountNumber = scanner.nextLine();
            	System.out.println("Enter the updated balance");
            	BigDecimal newBalance = scanner.nextBigDecimal();
            	accountService.updateBalance(accountNumber,newBalance);              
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

                
                break;

            case 7:

                

                break;

            case 8:

                
                break;

            case 9:

                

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
}
