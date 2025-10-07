package com.example.demo.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Department;

@Repository
public interface DepartmentDAO extends JpaRepository<Department, Integer>{
Department findBydepartmentname(String Deptname);

}
