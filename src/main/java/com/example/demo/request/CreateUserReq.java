package com.example.demo.request;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateUserReq {

	private String user_reference_id;
	private String user_email;
	private String user_phone;
	private String user_nik;
	private String user_npwp;
	private String user_fullname;
	private String user_birthdate;
	private String user_gender;
	private String user_phone_country;
	private String user_password;
}
