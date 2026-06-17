package com.suma.hibernate_learning.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "College")
public class College {
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Id
	@Column(name = "Id")
	private int Id;
	@Column(name = "name")
	private String name;
	@Column(name = "location")
	private String location;
	@OneToMany(mappedBy = "college" ,cascade =  CascadeType.ALL)
	private List<Students_C>students;
	

	public List<Students_C> getStudents() {
		return students;
	}

	public void setStudents(List<Students_C> students) {
		this.students = students;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public College(String name, String location) {
		super();
		this.name = name;
		this.location = location;
	}

	public College() {
		super();
		// TODO Auto-generated constructor stub
	}

}
