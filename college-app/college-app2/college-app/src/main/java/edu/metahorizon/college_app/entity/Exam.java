package edu.metahorizon.college_app.entity;


import jakarta.persistence.*;

// does the exam grading and shows the result


@Entity
@Table(name = "exams")
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


}
