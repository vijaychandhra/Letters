package com.example.demo.models;


import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString
public class Letter {
	
@Id
int letterId;
String letterName;
Date date;
boolean status;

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
public Date getDate() {
	return date;
}
public void setDate(Date date) {
	this.date = date;
}
public boolean isStatus() {
	return status;
}
public void setStatus(boolean status) {
	this.status = status;
}
@Override
public String toString() {
	return "Letter [letterId=" + letterId + ", letterName=" + letterName + ", date=" + date + ", status=" + status
			+ "]";
}




}
