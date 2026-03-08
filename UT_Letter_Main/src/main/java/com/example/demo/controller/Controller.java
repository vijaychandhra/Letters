package com.example.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.LetterFormat;
import com.example.demo.services.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class Controller {

	
	@Autowired
	Services services;

    
	
@GetMapping("/{letterName}")
public LetterFormat getMethodName(@PathVariable("letterName") String letterName) {
	
	LetterFormat letterformat= new LetterFormat();
	
		services.main(letterformat,letterName);
	
    return letterformat;
}


}
