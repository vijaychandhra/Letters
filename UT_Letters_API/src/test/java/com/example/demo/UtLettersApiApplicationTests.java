package com.example.demo;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.LetterFormat;
import com.example.demo.services.Services;

@SpringBootTest
class UtLettersApiApplicationTests {
	
	
	Services services;
	@Mock
	RestTemplate resttemplate;
	
	@BeforeEach
	public void setup() {
		services = new Services();
		services.setRestTemplate(resttemplate);
		
	}
	

	@Test
	void contextLoads() {
		
		when(resttemplate.getForObject(anyString(),Integer.class,anyString())).thenReturn(1);
		
		services.getLetterId();
		
		
	}

}
