package com.example.demo.Security;

import com.example.demo.Entity.Role;
import com.example.demo.Entity.Student;
import org.springframework.stereotype.Component;

@Component
public class RoleAuthorizationUtil {

    /**
     * Check if a student has the required role
     */
    public boolean hasRole(Student student, Role requiredRole) {
        return student != null && student.getRole() == requiredRole;
    }

    /**
     * Check if a student has any of the required roles
     */
    public boolean hasAnyRole(Student student, Role... roles) {
        if (student == null) {
            return false;
        }
        for (Role role : roles) {
            if (student.getRole() == role) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if a student has STUDENT role
     */
    public boolean isStudent(Student student) {
        return hasRole(student, Role.STUDENT);
    }

    /**
     * Check if a student has COLLEGE role
     */
    public boolean isCollege(Student student) {
        return hasRole(student, Role.COLLEGE);
    }

    /**
     * Check if a student has DEPARTMENT role
     */
    public boolean isDepartment(Student student) {
        return hasRole(student, Role.DEPARTMENT);
    }

    /**
     * Check if a student is admin (COLLEGE or DEPARTMENT)
     */
    public boolean isAdmin(Student student) {
        return hasAnyRole(student, Role.COLLEGE, Role.DEPARTMENT);
    }
}

