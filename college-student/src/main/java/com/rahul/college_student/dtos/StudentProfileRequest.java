package com.rahul.college_student.dtos;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public record StudentProfileRequest(

        @NotBlank(message = "Phone is required") String phone,

        @NotBlank(message = "Address is required") String address,

        LocalDate dateOfBirth) {

}
