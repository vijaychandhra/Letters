package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException.BadRequest;
import org.springframework.web.client.RestTemplate;

import com.example.demo.models.LetterFormat;
import com.example.demo.repo.FieldsRepo;
import com.example.demo.repo.LetterRepo;

@Service
public class Services {

    private final FieldsRepo fieldsRepo;
	@Autowired
	RestTemplate restTemplate;
	
	@Autowired
	LetterRepo letterRepo;

    Services(FieldsRepo fieldsRepo) {
        this.fieldsRepo = fieldsRepo;
    }

	public LetterFormat main(LetterFormat letterFormat, String letterName) {
		
		letterFormat.setLetterName(letterName);
		
		ResponseEntity responseEntity= getLetterId(letterName);

			if(	responseEntity.getStatusCode().equals(400)) {
				letterFormat.setLetterName(responseEntity.getBody().toString());
				
			}
			else {
				letterFormat.setLetterName(responseEntity.getBody().toString());

			}

		return letterFormat;

	}

	public ResponseEntity getLetterId(String letterName) {

		String string = "http://localhost:8080/getid/{offerletter}";
		try {
		return	ResponseEntity.ok(
			 restTemplate.getForObject(string, Integer.class, letterName));

		} catch (Exception e) {
			// TODO: handle exception
			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("No data found with"+letterName);
		}

	}
	
	public void name(String letterName) {
		letterRepo.findByLetterName(letterName);
		letterRepo.findById(1);
		
		
	}
	

}
