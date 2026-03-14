package com.example.demo.dto;

import com.example.demo.Entity.Role;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StudentResponseDto {
    private int studentId;
    private String studentName;
    private String email;
    private Role role;
    private String message;

    public StudentResponseDto() {
    }

    public StudentResponseDto(int studentId, String studentName, String email, Role role) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.role = role;
    }

    public StudentResponseDto(String message) {
        this.message = message;
    }

}

