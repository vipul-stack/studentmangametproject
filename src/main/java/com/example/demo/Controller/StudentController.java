package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.convert.DtoInstantiatingConverter;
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
import com.example.demo.ServiceImpl.StudentServiceImpl;
import com.example.demo.dto.LoginDto;
import com.example.demo.dto.ResetPasswordDto;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/students")
public class StudentController {

	@Autowired
	private StudentServiceImpl studentserviceImpl;
	
	@GetMapping("/getAllStudent")
	public List<Student> getAllStudents(){
		 List<Student> listOfStudent = studentserviceImpl.getAllStudents();
		 return listOfStudent;
	}
	@PostMapping("/add")
	public Boolean addStudentStatus(@RequestBody Student student) {
		Student s1=studentserviceImpl.createStudent(student);
		if(s1!=null) {
			return true;
		}
		return false;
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
	if(st!=null) {
		return true;
	}
	return false;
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
		if(s1!=null) {
			return true;
		}
		return false;
	}
	@PutMapping("/resetPassword")
public String resetPassword(@RequestBody ResetPasswordDto resetpass) {
		Student s1=studentserviceImpl.changePassword(resetpass.getId(), resetpass.getOldPass(), resetpass.getNewPass());
		if(s1!=null) {
			return "password changed";
		}
		return "something went wrong";
	}
	
	
}
