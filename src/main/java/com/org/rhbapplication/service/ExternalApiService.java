package com.org.rhbapplication.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalApiService {

	public String callGoogle() {
		RestTemplate restTemplate = new RestTemplate();
		String response = restTemplate.getForObject("https://www.google.com", String.class);
		return response;
	}
}
