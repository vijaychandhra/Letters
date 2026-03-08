package com.example.demo.models;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class LetterFormat {
	int letterId;
	String letterName;
	
	
	List<Map<String,String> > Fields2A;
	List<Map<String,String> > Fields;
	List<Map<String,String> > clientFields;
	List<Map<String,String> > derivedFields;
	public int getLetterId() {
		return letterId;
	}
	public void setLetterId(int letterId) {
		this.letterId = letterId;
	}
	public String getLetterName() {
		return letterName;
	}
	public void setLetterName(String letterName) {
		this.letterName = letterName;
	}
	public List<Map<String, String>> getFields2A() {
		return Fields2A;
	}
	public void setFields2A(List<Map<String, String>> fields2a) {
		Fields2A = fields2a;
	}
	public List<Map<String, String>> getFields() {
		return Fields;
	}
	public void setFields(List<Map<String, String>> fields) {
		Fields = fields;
	}
	public List<Map<String, String>> getClientFields() {
		return clientFields;
	}
	public void setClientFields(List<Map<String, String>> clientFields) {
		this.clientFields = clientFields;
	}
	public List<Map<String, String>> getDerivedFields() {
		return derivedFields;
	}
	public void setDerivedFields(List<Map<String, String>> derivedFields) {
		this.derivedFields = derivedFields;
	}
	@Override
	public String toString() {
		return "LetterFormat [letterId=" + letterId + ", letterName=" + letterName + ", Fields2A=" + Fields2A
				+ ", Fields=" + Fields + ", clientFields=" + clientFields + ", derivedFields=" + derivedFields + "]";
	}

	
	
}
