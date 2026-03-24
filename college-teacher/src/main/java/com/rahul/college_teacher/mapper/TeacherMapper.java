package com.rahul.college_teacher.mapper;

import java.util.ArrayList;
import java.util.List;

import com.rahul.college_teacher.dto.CreateTeacherRequest;
import com.rahul.college_teacher.dto.TeacherProfileRequest;
import com.rahul.college_teacher.dto.TeacherProfileResponse;
import com.rahul.college_teacher.dto.TeacherResponse;
import com.rahul.college_teacher.dto.TeacherSubjectRequest;
import com.rahul.college_teacher.dto.TeacherSubjectResponse;
import com.rahul.college_teacher.models.Teacher;
import com.rahul.college_teacher.models.TeacherProfile;
import com.rahul.college_teacher.models.TeacherSubject;

public class TeacherMapper {

    public static Teacher toEntity(CreateTeacherRequest request) {
        Teacher teacher = new Teacher(request.teacherCode(), request.firstName(), request.lastName(),
                request.email(), request.gender());

        if (request.profile() != null) {
            TeacherProfileRequest p = request.profile();

            TeacherProfile profile = new TeacherProfile(
                    p.phone(),
                    p.address(),
                    p.qualification(),
                    p.experienceYears());

            teacher.attachProfile(profile);
        }

        // Subjects
        if (request.subjects() != null) {
            for (TeacherSubjectRequest s : request.subjects()) {
                TeacherSubject subject = new TeacherSubject(
                        s.subjectCode(),
                        s.subjectName());
                teacher.addSubject(subject);
            }
        }
        return teacher;
    }

    public static TeacherResponse toTeacherResponse(Teacher teacher) {

        return new TeacherResponse(
                teacher.getId(),
                teacher.getTeacherCode(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getEmail(),
                teacher.getStatus(),
                teacher.getHireDate(),
                toProfileResponse(teacher.getProfile()),
                toSubjectResponses(teacher.getSubjects()),
                teacher.getCreatedAt(),
                teacher.getUpdatedAt());
    }

    private static TeacherProfileResponse toProfileResponse(TeacherProfile profile) {
        if (profile == null) {
            return null;
        }

        return new TeacherProfileResponse(
                profile.getPhone(),
                profile.getAddress(),
                profile.getQualification(),
                profile.getExperienceYears());
    }

    private static List<TeacherSubjectResponse> toSubjectResponses(
            List<TeacherSubject> subjects) {

        if (subjects == null || subjects.isEmpty()) {
            return List.of();
        }

        return subjects.stream()
                .map(s -> new TeacherSubjectResponse(
                        s.getSubjectCode(),
                        s.getSubjectName()))
                .toList();
    }

}
