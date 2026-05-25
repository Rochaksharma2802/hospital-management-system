package com.HospitalProj.HospitalManagement.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class UpdateDoctorRequest {

    @Size(max = 100, message = "Name can be max 100 characters")
    private String name;

    @Size(max = 100, message = "Specialization can be max 100 characters")
    private String specialization;

    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email can be max 100 characters")
    private String email;

}