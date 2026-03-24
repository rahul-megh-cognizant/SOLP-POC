package com.rahul.college_student.models;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    private String phone;
    private String address;
    private LocalDate dateOfBirth;

    public StudentProfile(String phone, String address, LocalDate dateOfBirth) {
        this.phone = phone;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
    }

    protected StudentProfile() {
    }
}
