package com.example.demo.services;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo.models.Client;
import com.example.demo.models.Derived;
import com.example.demo.models.Fields;
import com.example.demo.models.Letter;
@Component
public class Services {
	
	public static List<Letter> letterObjList = new ArrayList<>();
	
	public static List<Fields> fieldsObjList = new ArrayList<>();
	
	public static List<Client> clientObjList = new ArrayList<>();
	
	public static List<Derived> derivedObjList = new ArrayList<>();
	
	
	
	public void createLettterObj(List<String> lines){
		
		for(String string:lines) {
			String[] strings = string.split(",");
			System.out.println(strings[1]);
			
			Letter letter = new Letter();
			letter.setLetterId( Integer.parseInt(strings[0]));
			letter.setLetterName(strings[1]);
			if(strings[3].charAt(0)=='T') {
				letter.setStatus(true);
			}
			else {
				letter.setStatus(false);
			}
			//String b=strings[2];
			letter.setDate(Date.valueOf(strings[2]));
			
			letterObjList.add(letter);
		}
		
		return;
		
	}
	
	public void createFieldsObj(List<String> lines) {
		
		for(String string:lines) {
			String s[]= string.split(",");
			
			Fields fields = new Fields();
			fields.setFieldId(Integer.parseInt(s[0]));
			fields.setLetterId(Integer.parseInt(s[1]));
			fields.setFieldName(s[2]);
			fields.setFieldType(s[3]);
			fieldsObjList.add(fields);
		}
		
	}
	
	
	public void CreateClientObj(List<String> lines) {
		for(String string:lines) {
		 String [] s=	string.split(",");
		 
		 Client client = new Client();
		 client.setClientId(Integer.parseInt(s[0]));
		 client.setAccNo(Integer.parseInt(s[1]));
		 client.setFieldName(s[2]);
		 client.setFieldValue(s[3]);
		 clientObjList.add(client);
		}
		
	}
	
	
	public void CreateDerivedObj(List<String> lines) {
		for(String string:lines) {
		 String [] s=	string.split(",");
		 Derived derived = new Derived();
		 derived.setDerivedId(Integer.parseInt(s[0]));
		 derived.setFieldName(s[1]);
		 derived.setFieldValue(s[2]);
		 
		 derivedObjList.add(derived);
		 
		}
	}
	
	
	
	
	
	
	

}
