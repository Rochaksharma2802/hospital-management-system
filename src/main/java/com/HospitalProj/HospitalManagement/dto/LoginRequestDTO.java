package com.HospitalProj.HospitalManagement.dto;

import lombok.*;

@Data
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDTO {

    private String username;

    private String password;
}
