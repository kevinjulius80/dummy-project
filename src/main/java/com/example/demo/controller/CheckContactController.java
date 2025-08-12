package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.demo.config.CacheStore;
import com.example.demo.pojo.ResponseCheckContactWa;
import com.google.gson.Gson;

@RestController
public class CheckContactController {

	private static final Logger logger = LoggerFactory.getLogger(CheckContactController.class);
	
	Gson gson = new Gson();

	private final String dataStr = "{\"contacts\":[{\"input\":\"+628119108299\",\"status\":\"valid\",\"wa_id\":\"628119108299\"},{\"input\":\"+62816891022\",\"status\":\"valid\",\"wa_id\":\"62816891022\"},{\"input\":\"+62811960414\",\"status\":\"valid\",\"wa_id\":\"62811960414\"},{\"input\":\"+6281510183030\",\"status\":\"valid\",\"wa_id\":\"6281510183030\"},{\"input\":\"+628161408134\",\"status\":\"valid\",\"wa_id\":\"628161408134\"},{\"input\":\"+628122000081\",\"status\":\"valid\",\"wa_id\":\"628122000081\"}],\"meta\":{\"api_status\":\"stable\",\"version\":\"2.37.2\"}}";

	@Autowired
	CacheStore<String> cacheStoreLogin;
	
	@PostMapping("/check_contact")
	public ResponseEntity checkContarkStr(@RequestHeader(value = "Authorization") String authStr) {

		logger.info("auth = {}",authStr);
		String authFinal = authStr.replace("Bearer ", "");
		logger.info("authFinal = {}",authFinal);
		
		if(null == cacheStoreLogin.get(authFinal) || cacheStoreLogin.get(authFinal).equals("null")) {
			return (ResponseEntity) ResponseEntity.status(401).body("No auth");
		}
		
		ResponseCheckContactWa res = gson.fromJson(dataStr, ResponseCheckContactWa.class);
		return ResponseEntity.ok(res);
	}

	@RequestMapping("/check_contact_delay/{delay}")
	public ResponseCheckContactWa checkContarkStrDelay(@PathVariable int delay) throws InterruptedException {
		logger.info("start...");
		logger.info("delay = {} Ms",delay);
		Thread.sleep(delay * 1000);
		
		ResponseCheckContactWa res = gson.fromJson(dataStr, ResponseCheckContactWa.class);
		logger.info("finish...");
		return res;
	}
	
	@RequestMapping("/check_contact_exception")
	public ResponseCheckContactWa checkContarkStrException(){
		ResponseCheckContactWa ress = new ResponseCheckContactWa();
		
		int a = Integer.parseInt(dataStr);
		return ress;
	}
	
	@RequestMapping("/check_contact_no_auth")
	public ResponseEntity checkContarkStr() {
		
		ResponseCheckContactWa res = gson.fromJson(dataStr, ResponseCheckContactWa.class);
		return ResponseEntity.ok(res);
	}

}
