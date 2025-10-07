package com.example.demo.Entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import java.util.List;

@Entity
public class Department {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name = "Department_Id")
private int DepId;

@Column(name = "Department_Name",nullable = false)
private String departmentname;

@OneToMany(mappedBy ="department" ,cascade = CascadeType.ALL)
@JsonManagedReference
private List<Student> listStudent;

public int getDepId() {
	return DepId;
}

public void setDepId(int depId) {
	DepId = depId;
}

public String getDepartmentname() {
	return departmentname;
}

public void setDepartmentname(String departmentname) {
	this.departmentname = departmentname;
}

public List<Student> getListStudent() {
	return listStudent;
}

public void setListStudent(List<Student> listStudent) {
	this.listStudent = listStudent;
}
@Override
public String toString() {
    return "Department [depId=" + DepId + ", departmentName=" + departmentname + "]";
}



}
