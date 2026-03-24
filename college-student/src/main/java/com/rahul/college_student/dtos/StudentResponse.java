package com.rahul.college_student.dtos;

import java.time.Instant;

import com.rahul.college_student.models.enums.StudentStatus;

public record StudentResponse(
        Long id,
        String studentCode,
        String firstName,
        String lastName,
        String email,
        StudentStatus status,
        Instant createdAt,
        Instant updatedAt,
        StudentProfileResponse profile) {

}
