package com.api.account.exception;

import org.springframework.http.HttpStatus;

public class CustomException extends RuntimeException {

	private static final long serialVersionUID = 1L;
	private String errorSource;
	private HttpStatus httpstatus;
	public String getErrorSource() {
		return errorSource;
	}
	public void setErrorSource(String errorSource) {
		this.errorSource = errorSource;
	}
	public HttpStatus getHttpstatus() {
		return httpstatus;
	}
	public void setHttpstatus(HttpStatus httpstatus) {
		this.httpstatus = httpstatus;
	}
	public CustomException(HttpStatus httpstatus, String errorSource, String errorMsg) {
		super(errorMsg);
		this.errorSource = errorSource;
		this.httpstatus = httpstatus;
	}
}
