package com.rahul.college_student.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record CreateStudentRequest(
        @NotBlank(message = "Student code is mandatory") String studentCode,

        @NotBlank(message = "First name is required") String firstName,

        @NotBlank(message = "Last name is required") String lastName,

        @NotBlank(message = "Email is required") String email,

        @NotBlank(message = "Subject code is required") String subjectCode,

        @Valid StudentProfileRequest profile) {

}
