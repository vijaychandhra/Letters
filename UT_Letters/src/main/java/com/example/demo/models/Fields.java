package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class Fields {
	@Id
	private int fieldId;
	private int letterId;
	private String fieldName;
	 private String fieldType;
	 public int getFieldId() {
		 return fieldId;
	 }
	 public void setFieldId(int fieldId) {
		 this.fieldId = fieldId;
	 }
	 public int getLetterId() {
		 return letterId;
	 }
	 public void setLetterId(int letterId) {
		 this.letterId = letterId;
	 }
	 public String getFieldName() {
		 return fieldName;
	 }
	 public void setFieldName(String fieldName) {
		 this.fieldName = fieldName;
	 }
	 public String getFieldType() {
		 return fieldType;
	 }
	 public void setFieldType(String fieldType) {
		 this.fieldType = fieldType;
	 }
	 @Override
	 public String toString() {
		return "Fields [fieldId=" + fieldId + ", letterId=" + letterId + ", fieldName=" + fieldName + ", fieldType="
				+ fieldType + "]";
	 }
	 
	 

}
