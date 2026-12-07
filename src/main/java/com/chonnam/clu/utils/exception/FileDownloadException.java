package com.chonnam.clu.utils.exception;

public class FileDownloadException extends RuntimeException {
	
	public FileDownloadException(String message) {
        super(message);
    }
    
    public FileDownloadException(String message, Throwable cause) {
        super(message, cause);
    }

}
