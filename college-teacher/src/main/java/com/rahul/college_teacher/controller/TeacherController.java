package com.rahul.college_teacher.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rahul.college_teacher.dto.CreateTeacherRequest;
import com.rahul.college_teacher.dto.TeacherResponse;
import com.rahul.college_teacher.service.TeacherService;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private TeacherService teacherService;

    TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    ResponseEntity<TeacherResponse> createTeacher(@RequestBody CreateTeacherRequest body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.teacherService.createTeacher(body));
    }

    @GetMapping("/{id}")
    ResponseEntity<TeacherResponse> getTeacherById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.teacherService.getTeacherById(id));
    }

    @GetMapping("/all")
    ResponseEntity<List<TeacherResponse>> getAllTeachers() {
        return ResponseEntity.status(HttpStatus.OK).body(this.teacherService.getAll());
    }
}
