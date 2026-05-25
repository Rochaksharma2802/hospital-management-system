package com.HospitalProj.HospitalManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.boot.convert.DataSizeUnit;

import java.time.LocalDate;

@Data
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePatientRequest {

    @Size(max = 40, message = "Name can be max 40 characters")
    private String name;

    private LocalDate dateOfBirth;

    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email can be max 100 characters")
    private String email;

    @Size(max = 20, message = "Gender can be max 20 characters")
    private String gender;

    @Size(max = 10, message = "Blood group can be max 10 characters")
    private String bloodgrp;

}
