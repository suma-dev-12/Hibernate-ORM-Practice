package com.suma.hibernate_learning.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
@Entity
@Table(name="student_details")

public class Student_details {
	@Column (name="id")
	@Id
	private int id;
	@Column (name="email")
	private String email;
	@Column (name="course")
	private String course;
	@Column (name="DOB")
	private String DOB;
	@Column (name="Marks")
	private String marks;
	@Column (name="F_Name")
	private String father_name;
	@OneToOne (cascade = CascadeType.ALL)
	@JoinColumn(name="stud_details_id")
	private Student student;
	public Student_details(int id, String email, String course, String dOB, String marks, String father_name) {
		super();
		this.id = id;
		this.email = email;
		this.course = course;
		DOB = dOB;
		this.marks = marks;
		this.father_name = father_name;
		
	 
		
		
	}
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
	public Student_details() {
		
	}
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
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getDOB() {
		return DOB;
	}
	public void setDOB(String dOB) {
		DOB = dOB;
	}
	public String getMarks() {
		return marks;
	}
	public void setMarks(String marks) {
		this.marks = marks;
	}
	public String getFather_name() {
		return father_name;
	}
	public void setFather_name(String father_name) {
		this.father_name = father_name;
	}

	
	@Override
	public String toString() {
		return "StudentDetails [id=" + id 
				+ ", email=" + email 
				+ ", course=" + course 
				+ ", DOB=" + DOB 
				+ ", marks=" + marks 
				+ ", father_name=" + father_name 
				+ "]";
	}
	
	
	

}
