package com.HospitalProj.HospitalManagement.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CreateDoctorRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name can be max 100 characters")
    private String name;

    @Size(max = 100, message = "Specialization can be max 100 characters")
    private String specialization;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email can be max 100 characters")
    private String email;

}