package edu.metahorizon.college_app.entity;


import jakarta.persistence.*;

@Entity
@Table( name = "TeacherRecruitment")
public class TeacherRecruitment {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;

    @Column(nullable = false)
    private int teacherRecruitmentId;

    @Column(nullable = false)
    private String recruitmentStatus;   // if cancelled then for future use case to recurit

    @Column(nullable = false)
    private String courseDetail;




}
