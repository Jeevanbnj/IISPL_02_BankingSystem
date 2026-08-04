package com.iispl.exception;

public class DuplicateAccountException extends Exception {

	public DuplicateAccountException() {
		super("Account already exists");
	}
}
