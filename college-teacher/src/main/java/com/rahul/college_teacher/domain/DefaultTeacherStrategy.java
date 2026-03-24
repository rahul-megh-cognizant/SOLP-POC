package com.rahul.college_teacher.domain;

import com.rahul.college_teacher.dto.StudentCreatedEvent;
import com.rahul.college_teacher.models.Teacher;

public interface DefaultTeacherStrategy {

    public Teacher selectTeacher(StudentCreatedEvent event);

}
