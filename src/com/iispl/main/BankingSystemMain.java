package com.iispl.main;

import java.util.Scanner;

import com.iispl.model.Account;
import com.iispl.model.Cheque;
import com.iispl.repository.DataInitializer;
import com.iispl.service.AccountServiceImpl;
import com.iispl.service.ChequeServiceImpl;

public class BankingSystemMain {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

        AccountServiceImpl accountRepository = new AccountServiceImpl();
        ChequeServiceImpl chequeService = new ChequeServiceImpl(accountRepository);
        
        DataInitializer.loadData(accountRepository, chequeService);
        
        // Add code
        
	}
}
