package com.workforce.employee.specification;

import com.workforce.employee.entity.Employee;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.jpa.domain.Specification;

public class EmployeeSpecification {

    public static Specification<Employee> hasDepartment(String department){
        if(StringUtils.isBlank(department)){
            return null;
        }
        return (root, query, criteriaBuilder)
                ->criteriaBuilder.equal(root.get("department"), department);

    }

    public static Specification<Employee> hasLocation(String location){
        if(StringUtils.isBlank(location)){
            return null;
        }
        return (root, query, criteriaBuilder)
                ->criteriaBuilder.equal(root.get("location"), location);
    }

    public static Specification<Employee> hasStatus(String status){
        if(StringUtils.isBlank(status)){
            return null;
        }
        return (root, query, criteriaBuilder)
                ->criteriaBuilder.equal(root.get("status"), status);
    }
}
