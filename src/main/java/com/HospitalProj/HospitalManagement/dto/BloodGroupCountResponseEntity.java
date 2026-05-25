package com.HospitalProj.HospitalManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BloodGroupCountResponseEntity {

    private String Bloodgrp;
    private Long count;

}
