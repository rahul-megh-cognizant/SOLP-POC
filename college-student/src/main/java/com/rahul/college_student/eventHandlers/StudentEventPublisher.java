package com.rahul.college_student.eventHandlers;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.rahul.college_student.dtos.StudentCreatedEvent;
import com.rahul.college_student.models.Student;

@Service
public class StudentEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public StudentEventPublisher(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishStudentCreated(Student student) {
        StudentCreatedEvent event = new StudentCreatedEvent(student.getId(),
                student.getStudentCode(),
                student.getFirstName() + student.getLastName(),
                student.getEmail(),
                student.getSubjectCode(),
                student.getStatus());
        kafkaTemplate.send("student.created", student.getId().toString(), event);
    }
}
