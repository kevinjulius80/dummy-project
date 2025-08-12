package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MassageController {
	@PostMapping("/message")
	public String messageData() {
		return "{\r\n"
				+ "  \"kode\":\"asd\",\r\n"
				+ "  \"messageid\":\"asd\",\r\n"
				+ "  \"title\":\"testing\",\r\n"
				+ "  \"Keterangan\":\"keterangan\",\r\n"
				+ "  \"messages\": [\r\n"
				+ "    {\r\n"
				+ "      \"id\": \"a081c665-241f-4b34-9418-1fefeefdc70f\"\r\n"
				+ "    }\r\n"
				+ "  ],\r\n"
				+ "  \"errors\": [\r\n"
				+ "    {\r\n"
				+ "      \"code\": \"a081c665-241f-4b34-9418-1fefeefdc70f\",\r\n"
				+ "      \"title\": \"asdasd\"\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}";
	}
}
