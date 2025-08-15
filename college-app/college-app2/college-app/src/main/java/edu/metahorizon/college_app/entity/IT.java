package edu.metahorizon.college_app.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


//for making the announcements and approving the leave notices provided by the teachers

@Entity
@Table( name = "IT")
public class IT {

    @Id
    private int id;

    @Column(unique = true, nullable = false)
    private String deptCode;



}
