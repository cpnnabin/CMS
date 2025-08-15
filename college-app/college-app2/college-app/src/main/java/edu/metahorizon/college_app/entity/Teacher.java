package edu.metahorizon.college_app.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter

@Entity
@Table(name = "teachers")
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column( nullable = false)
    private String firstName;

    @Column( nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true, nullable = false)
    private String teacherId;

    @Column(nullable = false)
    private LocalDate dateOfJoining;

    @Column(unique = true, nullable = false)
    private String  phoneNumber;




    public Teacher() {};

    public Teacher(int id, String firstName, String lastName, String email, String teacherId, LocalDate dateOfJoining, String phoneNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.teacherId = teacherId;
        this.dateOfJoining = dateOfJoining;
        this.phoneNumber = phoneNumber;
    }
}
