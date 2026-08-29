package com.workforce.employee.service;

import com.workforce.employee.dto.EmployeeRequest;
import com.workforce.employee.dto.EmployeeResponse;
import com.workforce.employee.entity.Employee;
import com.workforce.employee.exception.EmployeeAlreadyExistsException;
import com.workforce.employee.exception.EmployeeNotFoundException;
import com.workforce.employee.repository.EmployeeRepository;
import com.workforce.employee.specification.EmployeeSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        if(employeeRepository.existsByEmployeeNumber(employeeRequest.getEmployeeNumber())){
            throw new EmployeeAlreadyExistsException("Employee already exists with employeeNumber: "+employeeRequest.getEmployeeNumber());
        }
        Employee employee = Employee.builder()
                .employeeNumber(employeeRequest.getEmployeeNumber())
                .firstName(employeeRequest.getFirstName())
                .lastName(employeeRequest.getLastName())
                .department(employeeRequest.getDepartment())
                .location(employeeRequest.getLocation())
                .status(employeeRequest.getStatus())
                .build();
        Employee savedEmployee = employeeRepository.save(employee);

        return EmployeeResponse.builder()
                .id(savedEmployee.getId())
                .employeeNumber(savedEmployee.getEmployeeNumber())
                .firstName(savedEmployee.getFirstName())
                .lastName(savedEmployee.getLastName())
                .department(savedEmployee.getDepartment())
                .location(savedEmployee.getLocation())
                .status(savedEmployee.getStatus())
                .build();
    }

    @Override
    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        return EmployeeResponse.builder()
                .id(employee.getId())
                .employeeNumber(employee.getEmployeeNumber())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .department(employee.getDepartment())
                .location(employee.getLocation())
                .status(employee.getStatus())
                .build();
    }


    @Override
    public Page<EmployeeResponse> getAllEmployees(String department, String location, String status, Pageable pageable) {
        Specification<Employee> specification = EmployeeSpecification.hasDepartment(department)
                .and(EmployeeSpecification.hasLocation(location))
                .and(EmployeeSpecification.hasStatus(status));
        Page<Employee> employeePage = employeeRepository.findAll(specification, pageable);

        return employeePage.map(employee -> EmployeeResponse.builder()
                .id(employee.getId())
                .employeeNumber(employee.getEmployeeNumber())
                .firstName(employee.getFirstName())
                .lastName(employee.getLastName())
                .department(employee.getDepartment())
                .location(employee.getLocation())
                .status(employee.getStatus())
                .build());
    }

    @Override
    public void deleteEmployee(Long id) {
        if(!employeeRepository.existsById(id)){
            throw new EmployeeNotFoundException("Employee not found with id: " + id);
        }
        employeeRepository.deleteById(id);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));

        if (employeeRepository.existsByEmployeeNumberAndIdNot(
                employeeRequest.getEmployeeNumber(),
                id)) {

            throw new EmployeeAlreadyExistsException(
                    "Employee already exists with employeeNumber: "
                            + employeeRequest.getEmployeeNumber()
            );
        }

        employee.setFirstName(employeeRequest.getFirstName());
        employee.setLastName(employeeRequest.getLastName());
        employee.setDepartment(employeeRequest.getDepartment());
        employee.setLocation(employeeRequest.getLocation());
        employee.setStatus(employeeRequest.getStatus());

        Employee updatedEmployee = employeeRepository.save(employee);

        return EmployeeResponse.builder()
                .id(updatedEmployee.getId())
                .employeeNumber(updatedEmployee.getEmployeeNumber())
                .firstName(updatedEmployee.getFirstName())
                .lastName(updatedEmployee.getLastName())
                .department(updatedEmployee.getDepartment())
                .location(updatedEmployee.getLocation())
                .status(updatedEmployee.getStatus())
                .build();
    }
}
