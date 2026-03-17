package com.example.demo.Entity;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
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

@ManyToOne
    @JoinColumn(name = "College_Id")
    private College college;





}
