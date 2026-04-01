package com.example.API.entities;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "STUDENT")
@Data

public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Scholar Number")
    private int id;

    @Column(name = "Name")
    public String name;

    @Column(name = "Marks")
    private int mark;
}
