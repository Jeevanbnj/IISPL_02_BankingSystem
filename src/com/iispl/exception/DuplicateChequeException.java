package com.iispl.exception;

public class DuplicateChequeException extends Exception {

	public DuplicateChequeException() {
		super("Cheque already exists");
	}
}
