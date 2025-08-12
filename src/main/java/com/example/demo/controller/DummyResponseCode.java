package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DummyResponseCode {

	@RequestMapping("/dummy_ress_code/{codeParam}")
	public ResponseEntity dummyResponse(@PathVariable int codeParam){
		
		if(codeParam == 200) {
			
			return (ResponseEntity) ResponseEntity.ok().body("success");
		}else {
			return (ResponseEntity) ResponseEntity.status(codeParam).body("failed...");
		}
	}
}
