package com.rahul.college_teacher.dto;

import java.util.List;

import com.rahul.college_teacher.models.enums.Gender;
import com.rahul.college_teacher.models.enums.TeacherStatus;

public record CreateTeacherRequest(
        String firstName,
        String lastName,
        String email,
        String teacherCode,
        TeacherStatus status,
        Gender gender,
        TeacherProfileRequest profile,
        List<TeacherSubjectRequest> subjects) {

}
