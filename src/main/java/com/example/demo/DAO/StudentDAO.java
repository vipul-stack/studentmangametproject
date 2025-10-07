package com.example.demo.DAO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Student;

@Repository
public interface StudentDAO extends JpaRepository<Student, Integer>{

	Student findByEmail(String email);
	Student findByUsername(String username);
}
