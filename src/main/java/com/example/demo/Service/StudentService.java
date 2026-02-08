package com.example.demo.Service;

import java.util.List;

import com.example.demo.Entity.Student;

public interface StudentService {

    List<Student> getAllStudents();

    Student getStudentById(int id);

    Student createStudent(Student student);

    Student updateStudent(int id, Student student);

    void deleteStudent(int id);

    List<Student> getStudentsByDepartment(int departmentId);

    Student login(String username, String password);

    Student changePassword(int studentId, String oldPassword, String newPassword);

}