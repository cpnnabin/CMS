package edu.metahorizon.college_app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter

@Entity
@Table(name = "students")
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String rollNumber;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Column(nullable = false)
    private String presentAddress;

    @Column(nullable = false)
    private String gender;

    @Column(unique = true, nullable = false)
    private String universityRegistrationNumber;

    @Column(nullable = false)
    private String semester;


    @OneToOne(mappedBy = "student")
    private Admission admission;




    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;




    public Student() {}

    public Student(int id, String firstName, String lastName, String email, String rollNumber, LocalDate dateOfBirth, String phoneNumber, String presentAddress, String gender, String universityRegistrationNumber, String semester) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.rollNumber = rollNumber;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.presentAddress = presentAddress;
        this.gender = gender;
        this.universityRegistrationNumber = universityRegistrationNumber;
        this.semester = semester;
    }
}
