package com.suma.hibernate_learning.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Reviews")
public class Reviews {
	@Id 
	@Column (name="Id")
	private int Id;
	@Column(name="Comment")
	private String comment;
	@ManyToOne(cascade = {CascadeType.MERGE,CascadeType.DETACH,CascadeType.PERSIST,CascadeType.REFRESH,CascadeType.REMOVE})
	@JoinColumn (name="Order_id")
	private Orders orders;
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Orders getOrders() {
		return orders;
	}
	public void setOrders(Orders orders) {
		this.orders = orders;
	}
	public Reviews(int id, String comment) {
		super();
		Id = id;
		this.comment = comment;
	}
	public Reviews() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public String toString() {
		return "ID:"+ Id +
				" Comment:"+comment;
	}

}
