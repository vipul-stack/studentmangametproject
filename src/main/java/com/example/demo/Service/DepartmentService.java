package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.Department;
import com.example.demo.Entity.Student;

public interface DepartmentService {
    List<Department> getAllDepartments();
    Department getDepartmentById(int id);
    Department createDepartment(Department department);
    Department updateDepartment(int id, Department department);
    void deleteDepartment(int id);
}
