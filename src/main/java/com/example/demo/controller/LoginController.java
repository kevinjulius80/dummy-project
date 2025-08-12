package com.example.demo.controller;

import java.util.HashMap;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.config.CacheStore;
import com.google.gson.Gson;

@RestController
public class LoginController {

	private static final Logger logger = LoggerFactory.getLogger(LoginController.class);

	Gson gson = new Gson();
	
	@Autowired
	CacheStore<String> cacheStoreLogin;
	
	

	@PostMapping("v13.0/113932707991966/login")
	public String login(@RequestHeader("Authorization") String authStr) {
		
		UUID uuid = UUID.randomUUID();
		String guid = uuid.toString();
		String authFinal = authStr.replace("Basic ", "");
		try {
			
			
			if(null == cacheStoreLogin.get(authFinal) || cacheStoreLogin.get(authFinal).equals("null")) {
				
				logger.info("put key = {} | token new = {}",authFinal, guid);				
				cacheStoreLogin.add(guid, guid, guid);
				cacheStoreLogin.add(authFinal, guid, guid);
				logger.info("getdata token = {}",cacheStoreLogin.get(authFinal));
				
			}else {
				
				logger.info("faound data authorization = {} | data token = {}",authFinal, cacheStoreLogin.get(authFinal));
			}
			
		} catch (Exception e) {
			logger.error("error...",e);
		}
		
		
		
		return "{\"token\":\""+guid+"\",\"expires_after\":\"2022-08-29 06:41:21+00:00\"}";
	}
	
	@GetMapping("/remove_token")
	public String removeToken(@RequestHeader("Authorization") String authStr) {
		String authFinal = authStr.replace("Basic ", "");
		logger.info(authFinal);
		String token = cacheStoreLogin.get(authFinal);
		cacheStoreLogin.add(authFinal, "null", null);
		cacheStoreLogin.add(token, "null", null);
		
		return cacheStoreLogin.get(authFinal);
	}
}
