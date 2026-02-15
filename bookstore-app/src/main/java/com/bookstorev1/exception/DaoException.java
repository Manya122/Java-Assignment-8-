package com.bookstorev1.exception;

public class DaoException extends Exception {
	private static final long serialVersionUID = -6333245074590270652L;

	public DaoException(String message, Throwable cause) {
        super(message, cause);
    }
}