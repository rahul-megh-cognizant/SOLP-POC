package com.rahul.college_student.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.rahul.college_student.dtos.CreateStudentRequest;
import com.rahul.college_student.dtos.StudentResponse;
import com.rahul.college_student.eventHandlers.StudentEventPublisher;
import com.rahul.college_student.mapper.StudentMapper;
import com.rahul.college_student.models.Student;
import com.rahul.college_student.models.UpdateStudentRequest;
import com.rahul.college_student.repository.StudentRepository;
import com.rahul.college_student.models.enums.StudentStatus;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    private StudentEventPublisher studentEventPublisher;

    public StudentService(StudentRepository studentRepository, StudentEventPublisher studentEventPublisher) {
        this.studentRepository = studentRepository;
        this.studentEventPublisher = studentEventPublisher;
    }

    @Transactional
    public StudentResponse createStudent(CreateStudentRequest request) {

        Student student = StudentMapper.toEntity(request);
        Student saved = studentRepository.save(student);
        studentEventPublisher.publishStudentCreated(student);

        return StudentMapper.toStudentResponse(saved);
    }

    public StudentResponse getStudentById(Long id) {
        Student student = this.studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        return StudentMapper.toStudentResponse(student);
    }

    public List<StudentResponse> getAllStudents() {
        List<Student> students = this.studentRepository.findAll();
        return students.stream().map(StudentMapper::toStudentResponse).toList();
    }

    @Transactional
    public StudentResponse updateStudent(UpdateStudentRequest request, Long id) {
        Student student = this.studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        if (request.firstName() == null || request.lastName() == null || request.email() == null
                || request.status() == null) {
            new RuntimeException("Incomplete details sent");
        }
        student.setFirstName(request.firstName());
        student.setLastName(request.lastName());
        student.setEmail(request.email());
        return StudentMapper.toStudentResponse(student);
    }

    @Transactional
    public boolean deleteStudent(Long id) {
        Student student = this.studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        student.setStatus(StudentStatus.SUSPENDED);
        return true;
    }

    @Transactional
    public StudentResponse toggleStudentStatus(StudentStatus status, Long id) {
        Student student = this.studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
        student.setStatus(status);
        return StudentMapper.toStudentResponse(student);
    }

    public List<StudentResponse> getStudentsByIdsList(List<Long> ids) {
        List<Student> students = this.studentRepository.findAllById(ids);
        return StudentMapper.toResponseList(students);
    }

}
