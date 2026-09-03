package com.workforce.employee.dto;


import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeBalanceRequest {
    private String employeeNumber;
    private String balanceName;
    private BigDecimal balanceValue;
    private String action;

}
