package com.HospitalProj.HospitalManagement.dto;

import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAppointmentRequest {

    private LocalDateTime appointmentDate;

    @Size(max = 500, message = "Reason can be max 500 characters")
    private String reason;
    private Long doctorId;

}