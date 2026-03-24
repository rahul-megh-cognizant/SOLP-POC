package com.rahul.college_student.mapper;

import java.util.List;

import com.rahul.college_student.dtos.CreateStudentRequest;
import com.rahul.college_student.dtos.StudentProfileRequest;
import com.rahul.college_student.dtos.StudentProfileResponse;
import com.rahul.college_student.dtos.StudentResponse;
import com.rahul.college_student.models.Student;
import com.rahul.college_student.models.StudentProfile;

public class StudentMapper {

    public static StudentResponse toStudentResponse(Student student) {
        return new StudentResponse(student.getId(), student.getStudentCode(), student.getFirstName(),
                student.getLastName(), student.getEmail(), student.getStatus(), student.getCreatedAt(),
                student.getUpdatedAt(), toProfileResponse(student.getProfile()));
    }

    public static StudentProfileResponse toProfileResponse(StudentProfile profile) {
        return new StudentProfileResponse(profile.getPhone(), profile.getAddress(), profile.getDateOfBirth());
    }

    public static Student toEntity(CreateStudentRequest request) {

        Student student = new Student(
                request.studentCode(),
                request.firstName(),
                request.lastName(),
                request.email(),
                request.subjectCode());

        if (request.profile() != null) {
            StudentProfileRequest p = request.profile();

            StudentProfile profile = new StudentProfile(
                    p.phone(),
                    p.address(),
                    p.dateOfBirth());

            student.attachProfile(profile);
        }

        return student;
    }

    public static List<StudentResponse> toResponseList(List<Student> students) {
        return students.stream().map(StudentMapper::toStudentResponse).toList();
    }

}
