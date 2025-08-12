package com.example.demo.Utils;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

import lombok.Data;

@Data
public class MyGlobal {

	private static HashMap<String, String> tokenGlobal = new HashMap<>();
	
	public static String getDataByKey(String param) {
		return tokenGlobal.get(param);
	}
	
	public static void setToken(HashMap<String, String> dataToken) {
		MyGlobal.tokenGlobal = dataToken;
	}
	
	public static void putToken(String key, String val) {
		tokenGlobal.put(key, val);
	}
	
	public static String encryptThisString(String input)
    {
        try {
            // getInstance() method is called with algorithm SHA-512
            MessageDigest md = MessageDigest.getInstance("SHA-512");
  
            // digest() method is called
            // to calculate message digest of the input string
            // returned as array of byte
            byte[] messageDigest = md.digest(input.getBytes());
  
            // Convert byte array into signum representation
            BigInteger no = new BigInteger(1, messageDigest);
  
            // Convert message digest into hex value
            String hashtext = no.toString(16);
  
            // Add preceding 0s to make it 32 bit
            while (hashtext.length() < 32) {
                hashtext = "0" + hashtext;
            }
  
            // return the HashText
            return hashtext;
        }
  
        // For specifying wrong message digest algorithms
        catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
  
	
	
}
