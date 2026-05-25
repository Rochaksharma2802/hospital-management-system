package com.HospitalProj.HospitalManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreatePatientRequest{

        @NotBlank(message = "Name is required")
        @Size(max = 40, message = "Name can be max 40 characters")
        String name;

        LocalDate dateOfBirth;

        @Email(message = "Invalid email format")
        @Size(max = 100, message = "Email can be max 100 characters")
        String email;

        @Size(max = 20, message = "Gender can be max 20 characters")
        String gender;

        @Size(max = 10, message = "Blood group can be max 10 characters")
        String bloodgrp;
}