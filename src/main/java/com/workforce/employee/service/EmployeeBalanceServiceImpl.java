package com.workforce.employee.service;

import com.workforce.employee.entity.Employee;
import com.workforce.employee.entity.EmployeeBalance;
import com.workforce.employee.exception.EmployeeNotFoundException;
import com.workforce.employee.repository.EmployeeBalanceRepository;
import com.workforce.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class EmployeeBalanceServiceImpl implements EmployeeBalanceService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeBalanceRepository employeeBalanceRepository;

    public EmployeeBalanceServiceImpl(EmployeeRepository employeeRepository, EmployeeBalanceRepository employeeBalanceRepository) {
        this.employeeRepository = employeeRepository;
        this.employeeBalanceRepository = employeeBalanceRepository;
    }

    @Override
    public void processBalance(String employeeNumber, String balanceName, BigDecimal balanceValue, String action) {
        try {
            Employee employee = employeeRepository.findByEmployeeNumber(employeeNumber)
                    .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with employeeNumber: " + employeeNumber));
            EmployeeBalance employeeBalance = employeeBalanceRepository.findByEmployeeEmployeeNumberAndBalanceName(employeeNumber, balanceName)
                    .orElse(null);

            if (employeeBalance == null) {
                employeeBalance = EmployeeBalance.builder()
                        .employee(employee)
                        .balanceName(balanceName)
                        .balanceValue(balanceValue)
                        .build();

            } else {
                if ("ADD".equalsIgnoreCase(action)) {
                    employeeBalance.setBalanceValue(employeeBalance.getBalanceValue().add(balanceValue));
                } else if ("SET".equalsIgnoreCase(action)) {
                    employeeBalance.setBalanceValue(balanceValue);
                }
            }
            employeeBalanceRepository.save(employeeBalance);

        }catch (EmployeeNotFoundException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Error processing balance for employeeNumber: " + employeeNumber + ", balanceName: " + balanceName + ", balanceValue: " + balanceValue + ", action: " + action, e);
        }

    }
}
