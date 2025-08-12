package com.example.demo.pojo;

import lombok.Data;

@Data
public class ResponseGetImageDetail {

	private String url;
	private String mime_type;
	private String sha256;
	private long file_size;
	private String id;
	private String messaging_product;
	private String mediaId;
	private String version;
}
