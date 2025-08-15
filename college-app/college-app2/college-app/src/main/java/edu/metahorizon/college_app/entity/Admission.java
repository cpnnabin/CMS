package edu.metahorizon.college_app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

@Entity
@Table(name = "admission")
public class Admission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String deptCode;

    @Column(unique = true, nullable = false)
    private String admissionId;

    @Column(nullable = false)
    private LocalDate enrolledYear;

    @Column(nullable = false)
    private String appliedCourse;

    @Column(nullable = false)
    private String feeStatus;


    @OneToOne
    @JoinColumn(name = "student_id") // FK in admission table
    private Student student;

}
