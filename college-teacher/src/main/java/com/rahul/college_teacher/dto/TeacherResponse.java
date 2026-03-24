package com.rahul.college_teacher.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import com.rahul.college_teacher.models.enums.TeacherStatus;

public record TeacherResponse(
                Long id,
                String teacherCode,
                String firstName,
                String lastName,
                String email,
                TeacherStatus status,
                Instant hireDate,
                TeacherProfileResponse profile,
                List<TeacherSubjectResponse> subjects,
                Instant createdAt,
                Instant updatedAt) {

}
