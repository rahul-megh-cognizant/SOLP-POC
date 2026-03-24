package com.rahul.college_teacher.dto;

import java.time.LocalDate;

public record StudentProfileEventResponse(
        String phone,
        String address,
        LocalDate dateOfBirth) {

}
