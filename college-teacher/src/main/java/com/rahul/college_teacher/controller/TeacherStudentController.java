package com.rahul.college_teacher.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.college_teacher.dto.TeacherStudentResponse;
import com.rahul.college_teacher.service.TeacherService;

@RestController
@RequestMapping("/teacher-students")
public class TeacherStudentController {

    private TeacherService teacherService;

    public TeacherStudentController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @GetMapping("/{id}")
    ResponseEntity<TeacherStudentResponse> getStudentsUnderTeacher(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.teacherService.fetchTeacherStudent(id));
    }
}
