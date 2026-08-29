package com.workforce.employee.service;

import com.workforce.employee.dto.EmployeeRequest;
import com.workforce.employee.dto.EmployeeResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeRequest employeeRequest);

    EmployeeResponse getEmployeeById(Long id);

    Page<EmployeeResponse> getAllEmployees(String department, String location, String status, Pageable pageable);

    void deleteEmployee(Long id);

    EmployeeResponse updateEmployee(Long id, @Valid EmployeeRequest employeeRequest);
}
