package com.iispl.main;

import java.util.Scanner;

import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.DataInitializer;
import com.iispl.service.AccountService;
import com.iispl.service.ChequeService;

public class BankingSystemMain {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        AccountService accountRepository = new AccountService();
        ChequeService chequeService = new ChequeService(accountRepository);
        
        DataInitializer.loadData(accountRepository, chequeService);
        
        // Add code
        
	}
}
