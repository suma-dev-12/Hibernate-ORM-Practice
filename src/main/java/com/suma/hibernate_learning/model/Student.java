package com.suma.hibernate_learning.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Student")
public class Student {
	@Column(name="roll")
	@Id
	private int roll;
	@Column(name="name")
	private String name;
	
	@OneToOne (mappedBy = "student",cascade = CascadeType.ALL)
	private Student_details stud_details;
	public Student() {
		
	}

	public Student(int roll, String name) {
		super();
		this.roll = roll;
		this.name = name;
	
	}

	public int getRoll() {
		return roll;
	}

	public void setRoll(int roll) {
		this.roll = roll;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	


	@Override
	public String toString() {
	    return "Roll : " + roll +
	           " Name : " + name;
	}

}