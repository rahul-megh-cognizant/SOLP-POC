package com.rahul.college_student.dtos;

import java.time.LocalDate;

public record StudentProfileResponse(
        String phone,
        String address,
        LocalDate dateOfBirth) {

}
