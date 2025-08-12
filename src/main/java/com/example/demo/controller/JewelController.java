package com.example.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;

@RestController
public class JewelController {

	private static final Logger logger = LoggerFactory.getLogger(JewelController.class);

	Gson gson = new Gson();
	
	@RequestMapping("/jewel-msg")
	public String sendMsg() {
		
		return "{\"messages\":[{\"id\":\"gBGHYoImBGNgnwIJmbuKVu_poSHe\"}]}";
	}
	
	@PostMapping("/jewel/{version}/{phoneNummberId}/messages")
	public String sendMsgWithVersion(@PathVariable String version, @PathVariable String phoneNummberId) {
		
		return "{\"messages\":[{\"id\":\"gBGHYoImBGNgnwIJmbuKVu_poSHe\", \"version\":\""+version+"\", \"phoneNummberId\":\""+phoneNummberId+"\" }]}";
	}
	
}
