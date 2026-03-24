package com.rahul.college_student.dtos;

import com.rahul.college_student.models.enums.StudentStatus;

public record StudentCreatedEvent(
        Long studentId,
        String studentCode,
        String name,
        String email,
        String subjectCode,
        StudentStatus status) {

}
