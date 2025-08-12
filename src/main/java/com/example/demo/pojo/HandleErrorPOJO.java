package com.example.demo.pojo;

import java.io.InputStream;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;

public class HandleErrorPOJO {

	private InputStream responseBody;
	private HttpHeaders responseHeader;
	private HttpStatus httpResponseCode;
	
	public InputStream getResponseBody() {
		return responseBody;
	}
	public void setResponseBody(InputStream responseBody) {
		this.responseBody = responseBody;
	}
	public HttpHeaders getResponseHeader() {
		return responseHeader;
	}
	public void setResponseHeader(HttpHeaders responseHeader) {
		this.responseHeader = responseHeader;
	}
	public HttpStatus getHttpResponseCode() {
		return httpResponseCode;
	}
	public void setHttpResponseCode(HttpStatus httpResponseCode) {
		this.httpResponseCode = httpResponseCode;
	}
	
	public HandleErrorPOJO(InputStream responseBody, HttpHeaders responseHeader, HttpStatus httpResponseCode) {

		this.responseBody = responseBody;
		this.responseHeader = responseHeader;
		this.httpResponseCode = httpResponseCode;
	}
	public HandleErrorPOJO() {
		// TODO Auto-generated constructor stub
	}
	
}
