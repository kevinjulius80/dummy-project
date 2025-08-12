package com.example.demo.config;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.gson.Gson;

import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CacheStore <T> {

	private static final Logger logger = LoggerFactory.getLogger(CacheStore.class);
	
	Gson gsonWA = new Gson();
	
	private Cache<String, T> cache;

    //Constructor to build Cache Store
    public CacheStore(int expiryDuration, TimeUnit timeUnit) {
        cache = CacheBuilder.newBuilder()
                .expireAfterWrite(expiryDuration, timeUnit)
                .concurrencyLevel(Runtime.getRuntime().availableProcessors())
                .build();
    }

    //Method to fetch previously stored record using record key
    public T get(String key) {
        return cache.getIfPresent(key);
    }

    //Method to put a new record in Cache Store with record key
    public void add(String key, T value, String guid) {
        if(key != null && value != null) {
            cache.put(key, value);
//            logger.info("{} | Record stored in {} | Cache with Key = {}", guid,value.getClass().getSimpleName(), key);
            logger.info("{} | Record stored in {} | Cache with Key = {}", guid,gsonWA.toJson(value), key);
        }
    }
    
    public void delet() {
    	logger.info("remove token");
    	cache.cleanUp();
    }
}