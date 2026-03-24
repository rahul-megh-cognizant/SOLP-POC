package com.rahul.college_student.models;

import com.rahul.college_student.models.enums.StudentStatus;

public record UpdateStudentRequest(
        String firstName,
        String lastName,
        String email,
        StudentStatus status
) {}
