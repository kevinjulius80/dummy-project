package com.example.demo.config;

import java.io.IOException;

import org.springframework.http.client.ClientHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.ResponseErrorHandler;

import com.example.demo.pojo.HandleErrorPOJO;


@Component
public class HttpErrorHandler implements ResponseErrorHandler {

	@Override
	public boolean hasError(ClientHttpResponse response) throws IOException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void handleError(ClientHttpResponse response) throws IOException {
		HandleErrorPOJO handleErrorPOJO = new HandleErrorPOJO();
		if (null != response.getStatusCode()) {
			handleErrorPOJO.setHttpResponseCode(response.getStatusCode());
		} if (null != response.getHeaders()) {
			handleErrorPOJO.setResponseHeader(response.getHeaders());
		} if (null != response.getBody()) {
			handleErrorPOJO.setResponseBody(response.getBody());
		}

	}

}