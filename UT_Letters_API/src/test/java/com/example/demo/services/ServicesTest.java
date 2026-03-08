package com.example.demo.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.LetterFormat;

@ExtendWith(MockitoExtension.class)
class ServicesTest {
	
	Services services;
	@Mock
	RestTemplate resttemplate;
	LetterFormat letterFormat;
	
	@BeforeEach
	public void setup() {
		services = new Services();
		letterFormat = new LetterFormat();
		services.setRestTemplate(resttemplate);
		services.letterFormat.setLetterName("vijay");
		
		
	}
	

	@Test
	void contextLoads() {
		
		when(letterFormat.getLetterName()).thenReturn("vijay");
		when(resttemplate.getForObject("http://localhost:8080/getid/{offerletter}",Integer.class,letterFormat.getLetterName())).thenReturn(1);
		
		services.getLetterId();
		
		
	}

}
