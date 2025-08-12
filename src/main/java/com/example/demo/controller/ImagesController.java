package com.example.demo.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.pojo.ResponseGetImageDetail;
import com.google.gson.Gson;

@RestController
//@RequestMapping("/image")
public class ImagesController {

private static final Logger logger = LoggerFactory.getLogger(ImagesController.class);
	
	Gson gson = new Gson();
	
	@Autowired
	RestTemplate restTemplate;
	
	@GetMapping("/download")
    public void download() throws IOException {
        String url = "https://picsum.photos/200";
        byte[] imageBytes = restTemplate.getForObject(url, byte[].class);
        Files.write(Paths.get("image.jpg"), imageBytes);
        
        
    }
	
	@PostMapping("/{version}/{mediaId}")
	public ResponseGetImageDetail getImage(@PathVariable String version, @PathVariable String mediaId) {
		ResponseGetImageDetail data = new ResponseGetImageDetail();
		data.setFile_size(13264);
		data.setId("724892598585981");
		data.setMessaging_product("whatsapp");
		data.setMime_type("image/jpeg");
		data.setSha256("3df79d34abbca99308e79cb94461c1893582604d68329a41fd4bec1885e6adb4");
		data.setUrl("https://picsum.photos/200");
		data.setVersion(version);
		data.setMediaId(mediaId);
		
		
		return data;
	}
	
	@GetMapping("/get-image")
	public ResponseEntity<Object> getImage() {
		String url = "https://picsum.photos/200";
		HttpHeaders headers = new HttpHeaders();
		

		HttpEntity<Void> requestEntity = new HttpEntity<>(headers);
		
		ResponseEntity<byte[]> responseHitFb = restTemplate.exchange(url, HttpMethod.GET, requestEntity,
				byte[].class);
		
		logger.info("response = {}", responseHitFb.getHeaders());
		logger.info("response contect type = {}", responseHitFb.getHeaders().getContentType());
		
		MediaType mediaType = MediaType.IMAGE_PNG;
		
		switch (responseHitFb.getHeaders().getContentType().toString()) {
		case "image/jpeg":
			logger.info("image/jpeg");
			mediaType = MediaType.IMAGE_JPEG;
			break;
			
		case "application/pdf":
			logger.info("application/pdf");
			mediaType = MediaType.APPLICATION_PDF;
			break;
			
		case "multipart/form-data":
			logger.info("multipart/form-data");
			mediaType = MediaType.MULTIPART_FORM_DATA;
			break;

		default:
			break;
		}
		
		return ResponseEntity.ok()
				.contentType(mediaType)
				.body(responseHitFb.getBody());
	}
	
	@PostMapping("v13.0/113932707991966/upload-file")
	public String uploadFile() {
		return "{\"id\" : \"a081c665-241f-4b34-9418-1fefeefdc70f\"}";
	}
	
}
