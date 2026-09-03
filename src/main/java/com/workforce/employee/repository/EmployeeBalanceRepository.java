package com.workforce.employee.repository;

import com.workforce.employee.entity.EmployeeBalance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeBalanceRepository extends JpaRepository<EmployeeBalance, Long> {

    Optional<EmployeeBalance> findByEmployeeEmployeeNumberAndBalanceName(String employeeNumber, String balanceName);
}
