package com.workforce.employee.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name="employee_balance", uniqueConstraints = @UniqueConstraint(name = "uk_employee_balance", columnNames = "employee_id, balance_name"))
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee employee;
    @Column(name = "balance_name", nullable = false)
    private String balanceName;
    @Column( nullable = false)
    private BigDecimal balanceValue;
}
