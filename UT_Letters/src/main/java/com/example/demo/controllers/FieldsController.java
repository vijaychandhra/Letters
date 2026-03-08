package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Fields;
import com.example.demo.repo.FieldsRepo;

@RestController
public class FieldsController {
	
	
	
	@Autowired
	FieldsRepo fieldsRepo;
	
	@GetMapping("/getlistoffields/{id}")
	 List<Fields> getListOfFields(@PathVariable int id){
		List<Fields> list = fieldsRepo.findAllByLetterId(id);
		
		return list;
		
		
	}
	

}
