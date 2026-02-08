package com.example.demo.Entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "Student_Details")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "Student_Id")
	private int studentId;

	@Column(name = "Student_Name", nullable = false)
	private String Studentname;

	@Column(name = "Student_Address")
	private String StudentAddress;

	@Column(name = "Student_Number")
	private long StudentNumber;

	@Column(name = "Student_Email", nullable = false)
	private String email;

    @JsonIgnore
	@Column(name = "Student_UserName", nullable = false, unique = true)
	private String username;

    @JsonIgnore
	@Column(name = "Student_password", nullable = false)
	private String password;

	@ManyToOne
	@JoinColumn(name = "Department_Id")
	@JsonBackReference
	private Department department;

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getStudentname() {
		return Studentname;
	}

	public void setStudentname(String studentname) {
		Studentname = studentname;
	}

	public String getStudentAddress() {
		return StudentAddress;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void setStudentAddress(String studentAddress) {
		StudentAddress = studentAddress;
	}

	public long getStudentNumber() {
		return StudentNumber;
	}

	public void setStudentNumber(long studentNumber) {
		StudentNumber = studentNumber;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", Studentname=" + Studentname + ", StudentAddress=" + StudentAddress
				+ ", StudentNumber=" + StudentNumber + ", email=" + email + ", department=" + department + "]";
	}

}
