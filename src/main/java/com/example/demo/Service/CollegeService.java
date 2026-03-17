package com.example.demo.Service;

import com.example.demo.Entity.College;
import com.example.demo.Entity.Department;

import java.util.List;

public interface CollegeService {
  List<Department> getAllDepartmentForCollege(Long collegeId);
  Department getDepartmentById(int departmentId);
  boolean deleteDepartmentById(int departmentId);
  Department saveDepartment(Long collegeId,Department department);


}
