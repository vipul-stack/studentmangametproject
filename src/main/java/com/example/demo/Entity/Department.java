package com.example.demo.Entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.Data;

import java.util.List;
@Data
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




}
