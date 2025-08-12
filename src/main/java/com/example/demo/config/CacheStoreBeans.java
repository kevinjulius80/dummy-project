package com.example.demo.config;
import java.util.concurrent.TimeUnit;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;



@Configuration
public class CacheStoreBeans {

	@Bean
	public CacheStore<String> LoginRespWai() {
		return new CacheStore<String>(30, TimeUnit.DAYS);
	}
}
