package com.example.demo.Entity;


import lombok.*;

import javax.persistence.Table;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "colleges")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class College {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "college_Id")
    private Long id;

    @Column(name = "college_Name", nullable = false)
    private String name;

    @Column(name = "college_Address")
    private String address;

    @Column(name = "college_Email", nullable = false, unique = true)
    private String email;

    @OneToMany(mappedBy = "college", cascade = CascadeType.ALL)
    List<Department> departments;

}
