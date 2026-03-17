package com.example.demo.ServiceImpl;

import com.example.demo.DAO.CollegeDAO;
import com.example.demo.DAO.DepartmentDAO;
import com.example.demo.Entity.College;
import com.example.demo.Entity.Department;
import com.example.demo.Service.CollegeService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CollegeServiceImpl implements CollegeService {

    private final CollegeDAO collegeDAO;

    private final DepartmentDAO departmentDAO;

    @Override
    public List<Department> getAllDepartmentForCollege(Long collegeId) {
        List<Department> departments = collegeDAO.findById(collegeId).orElseThrow(() -> new RuntimeException("College not found with id: " + collegeId)).getDepartments();
        return departments;
    }

    @Override
    public Department getDepartmentById(int departmentId) {
        return departmentDAO.findById(departmentId).orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));


    }


    @Override
    public boolean deleteDepartmentById(int departmentId) {
        if (departmentDAO.existsById(departmentId)) {
            departmentDAO.deleteById(departmentId);
            return true;
        }
        return false;
    }

    @Override
    public Department saveDepartment(Long collegeId, Department department) {
        College college = collegeDAO.findById(collegeId).orElseThrow(() -> new RuntimeException("College not found with id: " + collegeId));
        List<Department> deptList = college.getDepartments();
        if (deptList.contains(department)) {
            return departmentDAO.save(department);
        } else {
            throw new RuntimeException("Department not added to college with id: " + collegeId);

        }
    }
}
