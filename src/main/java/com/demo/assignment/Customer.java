package com.demo.assignment;

import java.time.LocalDate;

public class Customer {
	

	String customerId;
    String name;
    String email;
    String phoneNumber;
    String city;
    boolean isPrimeMember;
    LocalDate registrationDate;
	public Customer(String customerId, String name, String email, String phoneNumber, String city,
			boolean isPrimeMember, LocalDate registrationDate) {
		super();
		this.customerId = customerId;
		this.name = name;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.city = city;
		this.isPrimeMember = isPrimeMember;
		this.registrationDate = registrationDate;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public boolean isPrimeMember() {
		return isPrimeMember;
	}
	public void setPrimeMember(boolean isPrimeMember) {
		this.isPrimeMember = isPrimeMember;
	}
	public LocalDate getRegistrationDate() {
		return registrationDate;
	}
	public void setRegistrationDate(LocalDate registrationDate) {
		this.registrationDate = registrationDate;
	}
    
    


}
