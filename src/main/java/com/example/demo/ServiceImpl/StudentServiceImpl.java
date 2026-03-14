package com.example.demo.ServiceImpl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.DAO.DepartmentDAO;
import com.example.demo.DAO.StudentDAO;
import com.example.demo.Entity.Department;
import com.example.demo.Entity.Role;
import com.example.demo.Entity.Student;
import com.example.demo.Service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentDAO studentdao;
	
	@Autowired
	private DepartmentDAO depdao;

	//done
	@Override
	public List<Student> getAllStudents() {
		return studentdao.findAll();
	}

	//done
	@Override
	public Student getStudentById(int id) {
		return studentdao.findById(id).get();

	}
//done
	@Override
	public Student createStudent(Student student) {
		  student.setUsername(student.getStudentname().toLowerCase().replace(" ", "") + "0");
		    student.setPassword("dept123");
		    student.setRole(Role.STUDENT);

		   
		return studentdao.save(student);

	}

	//done
	@Override
	public Student updateStudent(int id, Student student) {
		Student stu = getStudentById(id);
		if (stu != null) {
			stu.setDepartment(student.getDepartment());
			stu.setEmail(student.getEmail());
			stu.setStudentAddress(student.getStudentAddress());
			stu.setStudentNumber(student.getStudentNumber());
			stu.setDepartment(student.getDepartment());
			studentdao.save(stu);
			return stu;
		}
		return null;

	}
//done
	@Override
	public void deleteStudent(int id) {
		studentdao.deleteById(id);

	}
//done
	@Override
	public List<Student> getStudentsByDepartment(int departmentId) {
		Department dep=depdao.findById(departmentId).get();
		return dep.getListStudent();
	}

	@Override
	public Student login(String username, String password) {
		Student stu=studentdao.findByUsername(username);
		if(stu!=null) {
			if(stu.getPassword().equals(password)) {
				return stu;
			}
		}
		return null;
	}

	@Override
	public Student changePassword(int studentId, String oldPassword, String newPassword) {
		Student stu=studentdao.findById(studentId).get();
        if (stu.getPassword().equals(oldPassword)) {
            stu.setPassword(newPassword);
            return studentdao.save(stu);
        }
        return null;
	}

}
