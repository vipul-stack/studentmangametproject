package com.example.demo.DAO;

import com.example.demo.Entity.College;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CollegeDAO extends JpaRepository<College, Long> {

}
