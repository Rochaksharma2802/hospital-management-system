package com.HospitalProj.HospitalManagement.dto;

import lombok.*;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseDTO {

    String jwt;

    Long id;
}
