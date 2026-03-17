package com.example.demo.Entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name = "Student_Details")
@AllArgsConstructor
@NoArgsConstructor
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

	@Enumerated(EnumType.STRING)
	@Column(name = "Student_Role", nullable = false)
	private Role role = Role.STUDENT;

    @Override
	public String toString() {
		return "Student [studentId=" + studentId + ", Studentname=" + Studentname + ", StudentAddress=" + StudentAddress
				+ ", StudentNumber=" + StudentNumber + ", email=" + email + ", role=" + role + ", department=" + department + "]";
	}

}
