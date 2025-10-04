package com.jspiders.com.OrderCustomerMTO.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name="Customertab")
public class Customer
{
	@Id
	private int customerid;
	private String customername;
	private String email;
	private String contact;
	private String password;

	public int getCustomerid() {
		return customerid;
	}
	public void setCustomerid(int customerid) {
		this.customerid = customerid;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

}
