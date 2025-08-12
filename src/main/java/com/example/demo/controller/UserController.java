package com.example.demo.controller;

import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.demo.Utils.MyGlobal;
import com.example.demo.config.RestTemplateConfig;
import com.example.demo.request.CreateUserReq;
import com.google.gson.Gson;

@RestController
public class UserController {
	
	String url = "https://staging.sehatigold.com/";
	String apikey = "7x965b5c880c49df9ed006471d53deb836721c42";
	String secret_key = "random_sandbox_key";
	
	MyGlobal myGlobal = new MyGlobal();
	
	@PostMapping("/createnewuser")
	public String createNewUser() {
		
		RestTemplate restTemplate = null;
		
		CreateUserReq createUserReq = new CreateUserReq();
		createUserReq.setUser_email("email@domain.com");
		createUserReq.setUser_phone("081111111111");
		createUserReq.setUser_password("password");
		createUserReq.setUser_nik("123456");
		createUserReq.setUser_npwp("123456");
		createUserReq.setUser_fullname("John Dow");
		createUserReq.setUser_birthdate("2022-03-18");
		createUserReq.setUser_gender("male");
		
		Gson gson = new Gson();
		
		String datarequest = gson.toJson(createUserReq);
		
		
//		System.out.println(datarequest);
		
		Timestamp timestamp = new Timestamp(System.currentTimeMillis());
		long timedata = timestamp.getTime();
		
		String signdata = myGlobal.encryptThisString();
				
		HttpHeaders headers = new HttpHeaders();
		//set headers
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("ApiKey", apikey);
		headers.set("Timestamp",Long.toString(timedata));
		headers.set("sign", datarequest);
		HttpEntity<String> request = new HttpEntity<>(datarequest, headers);
		
		String urlcreate = url+"/api/v1/account/daftar";
		
		String response = restTemplate.exchange(urlcreate, HttpMethod.POST, request, String.class).getBody();
		
		return response;
	}
}
