package com.example.API.entities;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "TEACHER")
@Data

public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="Unique ID")
    private int id;

    @Column(name="Name")
    private String name;

    @Column(name="Qualification")
    private String degree;
}
