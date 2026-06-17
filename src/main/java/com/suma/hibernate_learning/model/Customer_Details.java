package com.suma.hibernate_learning.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Customer_details")
public class Customer_Details {

	@Id
	@Column(name="id")
	private int id;
	@Column(name="email")
	private String email;
	@Column (name="phone")
	private long phone;
	@OneToOne(mappedBy = "customer_details",cascade =CascadeType.ALL)
	private Customer customer;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public Customer_Details(int id, String email, int phone) {
		super();
		this.id = id;
		this.email = email;
		this.phone = phone;
	}
	public Customer_Details() {
		
	}
	@Override
	public String toString() {
	    return "Id:"+id+
	    		"email:"+email+
	    		"phone:"+phone;
	}
	
	
	
	
	
}
