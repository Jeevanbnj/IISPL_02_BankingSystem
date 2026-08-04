package com.iispl.repository;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.iispl.model.Cheque;

public class NewChequesRepo {
	
	public static Set<Cheque> chequeSet = new HashSet<>();
	
	public static void loadCheques() {
		
		chequeSet.add(new Cheque(
		        "CHQ101", "ACC101",
		        new BigDecimal("25000"), "Kochi"));       // VALID

		chequeSet.add(new Cheque(
		        "CHQ102", "ACC102",
		        new BigDecimal("50000"), "Angamaly"));    // VALID

		chequeSet.add(new Cheque(
		        "CHQ103", "ACC103",
		        new BigDecimal("75000"), "Bangalore"));   // VALID

		chequeSet.add(new Cheque(
		        "CHQ104", "ACC104",
		        new BigDecimal("10000"), "Kochi"));       // VALID

		chequeSet.add(new Cheque(
		        "CHQ105", "ACC105",
		        new BigDecimal("100000"), "Angamaly"));   // VALID


		// Invalid account number
		chequeSet.add(new Cheque(
		        "CHQ106", "ACC999",
		        new BigDecimal("30000"), "Kochi"));       // INVALID

		// Invalid account number
		chequeSet.add(new Cheque(
		        "CHQ107", "ACC888",
		        new BigDecimal("45000"), "Bangalore"));   // INVALID

		// Invalid amount
		chequeSet.add(new Cheque(
		        "CHQ108", "ACC101",
		        new BigDecimal("-5000"), "Kochi"));       // INVALID

		// Zero amount
		chequeSet.add(new Cheque(
		        "CHQ109", "ACC102",
		        new BigDecimal("0"), "Angamaly"));        // INVALID
		
	}
	

}
