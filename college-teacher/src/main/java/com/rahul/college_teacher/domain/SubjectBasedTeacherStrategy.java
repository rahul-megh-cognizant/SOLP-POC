package com.rahul.college_teacher.domain;

import java.util.List;

import org.springframework.stereotype.Component;

import com.rahul.college_teacher.dto.StudentCreatedEvent;
import com.rahul.college_teacher.models.Teacher;
import com.rahul.college_teacher.models.TeacherSubject;
import com.rahul.college_teacher.repository.TeacherSubjectRepository;

@Component
public class SubjectBasedTeacherStrategy implements DefaultTeacherStrategy {

    private final TeacherSubjectRepository subjectRepository;

    public SubjectBasedTeacherStrategy(TeacherSubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public Teacher selectTeacher(StudentCreatedEvent event) {

        List<TeacherSubject> matches = subjectRepository.findBySubjectCode(event.subjectCode());

        if (matches.isEmpty()) {
            throw new IllegalStateException(
                    "No teacher found for subject " + event.subjectCode());
        }

        // Simple strategy: pick first
        return matches.get(0).getTeacher();
    }

}
