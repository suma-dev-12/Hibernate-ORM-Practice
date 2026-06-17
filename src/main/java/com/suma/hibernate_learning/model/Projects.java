package com.suma.hibernate_learning.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Projects")
public class Projects {
	@Id
	@Column(name="id")
	private int id;
	@Column(name="name")
	private String name;
	
	@ManyToMany(cascade = {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
	@JoinTable(name="employee_table",
	     joinColumns = @JoinColumn(name="project_id"),
	     inverseJoinColumns = @JoinColumn(name="emp_id"))
	   private List<Employee>employee;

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

	public List<Employee> getEmployee() {
		return employee;
	}

	public void setEmployee(List<Employee> employee) {
		this.employee = employee;
	}

	public Projects(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}

	public Projects() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
