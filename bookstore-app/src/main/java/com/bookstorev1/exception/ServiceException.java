package com.bookstorev1.exception;

public class ServiceException extends Exception {
	private static final long serialVersionUID = 8183518282562331846L;

	public ServiceException(String message) {
        super(message);
    }
}
