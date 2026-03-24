package com.rahul.college_teacher.dto;

import java.util.List;

import com.rahul.college_teacher.models.enums.TeacherStatus;

public record UpdateTeacherRequest(
        String firstName,
        String lastName,
        String email,
        TeacherStatus status,
        TeacherProfileRequest profile,
        List<TeacherSubjectRequest> subjects) {
}
