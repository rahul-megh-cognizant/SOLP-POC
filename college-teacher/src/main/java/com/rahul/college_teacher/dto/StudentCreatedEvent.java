package com.rahul.college_teacher.dto;

public record StudentCreatedEvent(
        Long studentId,
        String studentCode,
        String name,
        String email,
        String subjectCode,
        StudentStatus status) {

}
