package com.workforce.employee.controller;

import com.workforce.employee.dto.EmployeeBalanceRequest;
import com.workforce.employee.service.EmployeeBalanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employee-balances")
public class EmployeeBalanceController {
    private EmployeeBalanceService employeeBalanceService;

    public EmployeeBalanceController(EmployeeBalanceService employeeBalanceService) {
        this.employeeBalanceService = employeeBalanceService;
    }

    @PostMapping("/process")
    public ResponseEntity<Void> updateEmployeeBalances(@RequestBody EmployeeBalanceRequest request) {
        employeeBalanceService.processBalance(request.getEmployeeNumber(), request.getBalanceName(), request.getBalanceValue(), request.getAction());
        return ResponseEntity.ok().build();
    }
}
