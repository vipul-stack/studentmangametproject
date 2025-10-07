package com.example.demo.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DAO.DepartmentDAO;
import com.example.demo.DAO.StudentDAO;
import com.example.demo.Entity.Department;
import com.example.demo.Entity.Student;
import com.example.demo.Service.DepartmentService;

@Service
public class DepartmentServiceImpl implements DepartmentService {

	@Autowired
	private DepartmentDAO deppartmentDao;
	@Autowired
	private StudentDAO studentdao;
	@Override
	public List<Department> getAllDepartments() {
		return deppartmentDao.findAll();
	}
	@Override
	public Department getDepartmentById(int id) {
		return deppartmentDao.findById(id).get();
	}
	@Override
	public Department createDepartment(Department department) {
		return deppartmentDao.save(department);
	}
	@Override
	public Department updateDepartment(int id, Department department) {
	Department dep=getDepartmentById(id);
	if(dep!=null) {
		dep.setDepartmentname(department.getDepartmentname());
		dep.setListStudent(department.getListStudent());
		deppartmentDao.save(dep);
		return dep;
	}return null;
	}
	@Override
	public void deleteDepartment(int id) {
		deppartmentDao.delete(getDepartmentById(id));
		
	}

	
}
