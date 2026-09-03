package com.workforce.employee.service;

import java.math.BigDecimal;

public interface EmployeeBalanceService {
    public void processBalance(String employeeNumber, String balanceName, BigDecimal balanceValue, String action);
}
