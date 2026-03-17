package com.example.demo.Controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Student;
import com.example.demo.Security.RoleAuthorizationUtil;
import com.example.demo.ServiceImpl.StudentServiceImpl;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.ResetPasswordDto;
import com.example.demo.dto.StudentResponseDto;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/students")
public class StudentController {


	@Autowired
	private StudentServiceImpl studentserviceImpl;
	
	@Autowired
	private RoleAuthorizationUtil roleAuthorizationUtil;

	@GetMapping("/getAllStudent")
	public List<Student> getAllStudents(){
        return studentserviceImpl.getAllStudents();
	}


	@PostMapping("/add")
	public Boolean addStudentStatus(@RequestBody Student student) {
		Student s1=studentserviceImpl.createStudent(student);
        return s1 != null;
    }
//	@GetMapping("/getbyemail/{email}")
//	public String findStudentByStudentEmailId(@PathVariable String email) {
//	
//	Student s1=studentserviceImpl.GetStudentByEmail(email);
//	if(s1!=null) {
//		return "Student found "+s1;
//	}
//	return "Student Not Found ";
//	}
	
	@PutMapping("/updatestudent/{id}")
	public boolean updateStudentDetails(@PathVariable int id,@RequestBody Student stu) {
		Student st=studentserviceImpl.updateStudent(id, stu);
        return st != null;
    }
	@DeleteMapping("/delete/{id}")
	public void deleteStudent(@PathVariable int id) {
		studentserviceImpl.deleteStudent(id);
	}
	
	@GetMapping("/getStudentByDept/{id}")
	public List<Student> getStudentByDepartmentID(@PathVariable int id){
		return studentserviceImpl.getStudentsByDepartment(id);
	}
	
	@GetMapping("/getStudentByStudentId/{id}")
	public Student getStudentByStudentID(@PathVariable int id) {
		return studentserviceImpl.getStudentById(id);
	}
	@PostMapping("/login")
	public boolean loginprocess(@RequestBody LoginDto dto) {
		Student s1 =studentserviceImpl.login(dto.getUserName(), dto.getPassword());
        return s1 != null;
    }
	@PutMapping("/resetPassword")
public String resetPassword(@RequestBody ResetPasswordDto resetpass) {
		Student s1=studentserviceImpl.changePassword(resetpass.getId(), resetpass.getOldPass(), resetpass.getNewPass());
		if(s1!=null) {
			return "password changed";
		}
		return "something went wrong";
	}
	
	@GetMapping("/role/{id}")
	public StudentResponseDto getStudentRole(@PathVariable int id) {
		Student student = studentserviceImpl.getStudentById(id);
		if (student != null) {
			return new StudentResponseDto(student.getStudentId(), student.getStudentname(), student.getEmail(), student.getRole());
		}
		return new StudentResponseDto("Student not found");
	}

	@GetMapping("/checkRole/{id}/{role}")
	public boolean checkStudentRole(@PathVariable int id, @PathVariable String role) {
		Student student = studentserviceImpl.getStudentById(id);
		if (student != null) {
			try {
				return roleAuthorizationUtil.hasRole(student, Enum.valueOf(com.example.demo.Entity.Role.class, role.toUpperCase()));
			} catch (IllegalArgumentException e) {
				return false;
			}
		}
		return false;
	}

}
