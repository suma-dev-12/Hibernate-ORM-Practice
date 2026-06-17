package com.suma.hibernate_learning.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Customer")
public class Customer {
	@Id
	@Column(name="Id")
	private int id;
	@Column(name="name")
	private String name;
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="cust_details")
	private Customer_Details customer_details;
	@OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    private List<Orders>order;
    

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Customer_Details getCustomer_details() {
		return customer_details;
	}
	public void setCustomer_details(Customer_Details customer_details) {
		this.customer_details = customer_details;
	}
	public Customer(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public Customer() {
		
	}
	
	@Override
	public String toString() {
		return "Id:"+id+
				"name:"+name+
				"Customer_details["+customer_details+"]";
	}
	
	

}
