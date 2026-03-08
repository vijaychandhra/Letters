package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.Letter;
import com.example.demo.repo.LetterRepo;

@RestController
public class LetterController {

    @Autowired
    private LetterRepo letterRepo;
  
    @GetMapping("/getid/{offerletter}")
    public int getId(@PathVariable String offerletter) {

        List<Letter> letters = letterRepo.findByLetterName(offerletter);
        if(letters.size()>0) {
        	System.out.println(letters.size());

            return letters.get(0).getLetterId(); // 👈 THIS is sent to browser
        	
        }
        else {
        	System.out.println("no id");
        	return 0;
        }
        
    }
    
    
    
}
