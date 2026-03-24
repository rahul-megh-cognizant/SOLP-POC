package com.rahul.college_teacher.eventHandlers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import com.rahul.college_teacher.domain.DefaultTeacherStrategy;
import com.rahul.college_teacher.dto.StudentCreatedEvent;
import com.rahul.college_teacher.models.StudentTeacherAssignment;
import com.rahul.college_teacher.models.Teacher;
import com.rahul.college_teacher.repository.StudentTeacherAssignmentRepository;

@Service
public class StudentEventListener {

    private final DefaultTeacherStrategy defaultTeacherStrategy;
    private final StudentTeacherAssignmentRepository assignmentRepository;

    public StudentEventListener(
            DefaultTeacherStrategy defaultTeacherStrategy,
            StudentTeacherAssignmentRepository assignmentRepository) {
        this.defaultTeacherStrategy = defaultTeacherStrategy;
        this.assignmentRepository = assignmentRepository;
    }

    @KafkaListener(topics = "student.created", groupId = "teacher-group")
    public void handleStudentCreatedEvent(StudentCreatedEvent event) {
        if (assignmentRepository.existsByStudentId(event.studentId())) {
            return;
        }

        Teacher subjectTeacher = defaultTeacherStrategy.selectTeacher(event);
        this.assignmentRepository.save(new StudentTeacherAssignment(event.studentId(), subjectTeacher));
    }

    @KafkaListener(topics = "student.created.DLT", groupId = "teacher-group-dlt")
    public void handleStudentCreatedDLT(StudentCreatedEvent event,
            @Header(KafkaHeaders.EXCEPTION_MESSAGE) String errorMessage) {
        System.err.println("DLT message received: " + event);
        System.err.println("Reason: " + errorMessage);
    }
}
