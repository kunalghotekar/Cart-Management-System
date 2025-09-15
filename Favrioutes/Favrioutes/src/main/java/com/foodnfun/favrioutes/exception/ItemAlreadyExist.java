package com.foodnfun.favrioutes.exception;

public class ItemAlreadyExist extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ItemAlreadyExist(String message) {
        super(message);
    }
}
