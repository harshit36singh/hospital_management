package com.example.hospital_management.entities;

import java.time.LocalDate;

import org.hibernate.annotations.CreationTimestamp;

import com.example.hospital_management.entities.type.BloodGroupEnum;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.ToString;

public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_patient", nullable = false, length = 40)
    private String name;

    @ToString.Exclude
    private LocalDate birthdate;

    @Column(nullable = false, unique = true)
    private String email;

    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupEnum bloodgroup;

    
}

