package com.rahul.college_teacher.mapper;

import java.util.List;

import com.rahul.college_teacher.dto.StudentEventResponse;
import com.rahul.college_teacher.dto.TeacherResponse;
import com.rahul.college_teacher.dto.TeacherStudentResponse;

public class StudentTeacherMapper {

    public static final TeacherStudentResponse toResponse(TeacherResponse teacher,
            List<StudentEventResponse> students) {
        return new TeacherStudentResponse(
                teacher.id(),
                teacher.teacherCode(),
                teacher.firstName(),
                teacher.lastName(),
                teacher.email(),
                teacher.status(),
                teacher.hireDate(),
                teacher.profile(),
                teacher.subjects(),
                teacher.createdAt(),
                teacher.updatedAt(),
                students);
    }

}
