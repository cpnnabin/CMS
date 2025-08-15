package edu.metahorizon.college_app.entity;


import jakarta.persistence.*;
import jdk.jfr.Enabled;

@Entity
@Table (name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;



}
