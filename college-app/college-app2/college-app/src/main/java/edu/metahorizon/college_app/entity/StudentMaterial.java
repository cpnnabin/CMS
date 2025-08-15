package edu.metahorizon.college_app.entity;


import jakarta.persistence.*;


// provided by teacher , saved in the database  , student fetch and see the resources

@Entity
@Table( name = "student_materials")
public class StudentMaterial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String materials;

    @Column(nullable = false)
    private String providedBy;

    @Column(unique = true, nullable = false)
    private String courseCode;

    @Column(unique = true, nullable = false)
    private String subjectCode;



}
