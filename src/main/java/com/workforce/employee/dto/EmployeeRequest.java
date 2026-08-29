package com.workforce.employee.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class EmployeeRequest {
    @NotBlank(message = "Employee number is required")
    private String employeeNumber;
    @NotBlank(message = "First name is required")
    private String firstName;
    @NotBlank(message = "Last name is required")
    private String lastName;
    @NotBlank(message = "Department is required")
    private String department;
    @NotBlank(message = "Location is required")
    private String location;
    @NotBlank(message = "Status is required")
    private String status;

}
