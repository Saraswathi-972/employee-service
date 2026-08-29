package com.workforce.employee.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employees", uniqueConstraints = {
@UniqueConstraint(name = "uk_employee_number", columnNames = "employee_number")
})
@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @Column(name="first_name", nullable = false)
    private String firstName;
    @Column(name="last_name", nullable = false)
    private String lastName;
    @Column(name="employee_number", nullable = false)
    private String employeeNumber;
    @Column(nullable = false)
    private String department;
    @Column(nullable = false)
    private String location;
    @Column(nullable = false)
    private String status;
}
