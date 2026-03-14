package com.example.demo.Entity;

import lombok.Getter;

@Getter
public enum Role {
    STUDENT("STUDENT"),
    COLLEGE("COLLEGE"),
    DEPARTMENT("DEPARTMENT");

    private final String displayName;

    Role(String displayName) {
        this.displayName = displayName;
    }

}

