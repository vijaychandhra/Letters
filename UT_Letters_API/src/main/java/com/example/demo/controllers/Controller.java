package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.LetterFormat;
import com.example.demo.services.Services;

@RestController
public class Controller {

	@Autowired
	RestTemplate restTemplate;

	@Autowired
	Services services;

	@GetMapping("/favicon.ico")
	@ResponseBody
	void disableFavicon() {
	}

	@GetMapping("/{letter_name}")
	public LetterFormat name(@PathVariable String letter_name) {

		services.setLetterName(letter_name);

		services.getLetterId();

		services.getAllFileds();

		services.getClientValues();
		
		services.getAllDerivedValues();

		//services.get2AFields();
		//services.getAFields();
		
		

		return Services.letterFormat;

	}

	

}
