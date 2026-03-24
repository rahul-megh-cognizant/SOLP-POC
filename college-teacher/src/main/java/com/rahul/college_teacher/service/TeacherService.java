package com.rahul.college_teacher.service;

import java.util.List;

import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.rahul.college_teacher.dto.CreateTeacherRequest;
import com.rahul.college_teacher.dto.StudentEventResponse;
import com.rahul.college_teacher.dto.TeacherResponse;
import com.rahul.college_teacher.dto.TeacherStudentResponse;
import com.rahul.college_teacher.mapper.StudentTeacherMapper;
import com.rahul.college_teacher.mapper.TeacherMapper;
import com.rahul.college_teacher.models.Teacher;
import com.rahul.college_teacher.repository.StudentTeacherAssignmentRepository;
import com.rahul.college_teacher.repository.TeacherRepository;
import com.rahul.college_teacher.utils.TeacherConstants;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class TeacherService {

    private TeacherRepository teacherRepository;
    private StudentTeacherAssignmentRepository studentTeacherAssignmentRepository;
    private RestTemplate restTemplate;

    TeacherService(TeacherRepository teacherRepository,
            StudentTeacherAssignmentRepository studentTeacherAssignmentRepository,
            RestTemplate restTemplate) {
        this.teacherRepository = teacherRepository;
        this.studentTeacherAssignmentRepository = studentTeacherAssignmentRepository;
        this.restTemplate = restTemplate;
    }

    public TeacherResponse createTeacher(CreateTeacherRequest request) {
        Teacher saved = this.teacherRepository.save(TeacherMapper.toEntity(request));
        return TeacherMapper.toTeacherResponse(saved);
    }

    public TeacherResponse getTeacherById(Long id) {
        Teacher teacher = this.teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found of id: " + id));
        return TeacherMapper.toTeacherResponse(teacher);
    }

    public List<TeacherResponse> getAll() {
        List<Teacher> teachers = this.teacherRepository.findAll();
        return teachers.stream()
                .map(TeacherMapper::toTeacherResponse)
                .toList();
    }

    @CircuitBreaker(name = "getStudentsListCB", fallbackMethod = "fallback")
    public TeacherStudentResponse fetchTeacherStudent(Long id) {
        Teacher response = this.teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        TeacherResponse teacher = TeacherMapper.toTeacherResponse(response);
        List<Long> studentIds = this.studentTeacherAssignmentRepository.findStudentIdsByTeacherId(id);

        if (studentIds.isEmpty()) {
            throw new ResourceNotFoundException("StudentTeacherAssignment not found for teacher id: " + id);
        }

        HttpEntity<List<Long>> requestEntity = new HttpEntity<>(studentIds);
        String url = "http://localhost:8081/api/v1/students/ids";

        ResponseEntity<List<StudentEventResponse>> apiResponse = restTemplate
                .exchange(url, HttpMethod.POST, requestEntity, new ParameterizedTypeReference<>() {
                });

        if (apiResponse.getStatusCode() == HttpStatus.OK) {
            List<StudentEventResponse> students = apiResponse.getBody();
            return StudentTeacherMapper.toResponse(teacher, students);
        }

        return null;
    }

    public TeacherStudentResponse fallback(Long id, Throwable ex) {
        System.out.println("Student serice not avaiable" + ex.getMessage());
        ex.printStackTrace();
        return null;
    }

}
