package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Derived {
	@Id
	private int  derivedId;
	private String fieldName;
	private String  fieldValue;
	
	public int getDerivedId() {
		return derivedId;
	}

	public void setDerivedId(int derivedId) {
		this.derivedId = derivedId;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldValue() {
		return fieldValue;
	}

	public void setFieldValue(String fieldValue) {
		this.fieldValue = fieldValue;
	}

	@Override
	public String toString() {
		return "Derived [derivedId=" + derivedId + ", fieldName=" + fieldName + ", fieldValue=" + fieldValue + "]";
	}

	
	
	
	

}
