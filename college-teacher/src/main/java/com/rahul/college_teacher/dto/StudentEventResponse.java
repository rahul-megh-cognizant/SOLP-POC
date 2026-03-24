package com.rahul.college_teacher.dto;

import java.time.Instant;

public record StudentEventResponse(
        Long id,
        String studentCode,
        String firstName,
        String lastName,
        String email,
        StudentStatus status,
        Instant createdAt,
        Instant updatedAt,
        StudentProfileEventResponse profile) {

}
