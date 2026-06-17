package com.suma.hibernate_learning.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Students_c")
public class Students_C {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="Stu_id")
	private int id;
	@Column(name="Stu_name")
	private String name;
	@Column(name="course")
	
	private String  course;
	public Students_C() {
		super();
		// TODO Auto-generated constructor stub
	}
	public College getCollege() {
		return college;
	}
	public void setCollege(College college) {
		this.college = college;
	}
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="College_id")
	private College college;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public Students_C(String name, String course) {
		super();
		this.name = name;
		this.course = course;
	}
	
	
	
	
	
	
	

}
