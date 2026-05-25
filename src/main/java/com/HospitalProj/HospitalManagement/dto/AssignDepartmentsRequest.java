package com.HospitalProj.HospitalManagement.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.Set;

@Data
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class AssignDepartmentsRequest {

    @NotEmpty(message = "departmentIds cannot be empty")
    private Set<Long> departmentIds;

    public Set<Long> getDepartmentIds() { return departmentIds; }
    public void setDepartmentIds(Set<Long> departmentIds) { this.departmentIds = departmentIds; }
}