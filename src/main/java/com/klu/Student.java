package com.klu;

import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    @Schema(description = "Student ID", example = "1")
    private Long id;

    @Schema(description = "Student Name", example = "Sampath")
    private String name;

    @Schema(description = "Student Email", example = "sampath@gmail.com")
    private String email;

    @Schema(description = "Course", example = "CSE")
    private String course;

    // getters & setters
}