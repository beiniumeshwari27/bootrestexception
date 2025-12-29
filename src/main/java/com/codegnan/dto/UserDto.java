package com.codegnan.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
private Integer userId;
@Size(min=3,max=20,message="First Name must be between 3 to 20 characters")
private String fname;
@NotNull(message="lname cannot be null")
private String lname;
@Email(message="Invalid Email format")
private String emailAddress;
@Size(min=10,max=10,message="Phone number must be 10 digits")
private String phone;
public UserDto() {
	super();
	// TODO Auto-generated constructor stub
}
public UserDto(Integer userId, String fname, String lname, String emailAddress, String phone) {
	super();
	this.userId = userId;
	this.fname = fname;
	this.lname = lname;
	this.emailAddress = emailAddress;
	this.phone = phone;
}
public Integer getUserId() {
	return userId;
}
public void setUserId(Integer userId) {
	this.userId = userId;
}
public String getFname() {
	return fname;
}
public void setFname(String fname) {
	this.fname = fname;
}
public String getLname() {
	return lname;
}
public void setLname(String lname) {
	this.lname = lname;
}
public String getEmailAddress() {
	return emailAddress;
}
public void setEmailAddress(String emailAddress) {
	this.emailAddress = emailAddress;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}

}