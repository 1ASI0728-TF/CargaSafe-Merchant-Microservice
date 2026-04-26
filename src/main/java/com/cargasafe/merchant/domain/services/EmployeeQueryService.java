package com.cargasafe.merchant.domain.services;

import com.cargasafe.merchant.domain.model.entities.Employee;
import com.cargasafe.merchant.domain.model.queries.GetAllEmployeesQuery;
import com.cargasafe.merchant.domain.model.queries.GetEmployeeByIdQuery;
import com.cargasafe.merchant.domain.model.queries.GetEmployeesByMerchantIdQuery;

import java.util.List;

public interface EmployeeQueryService {
    List<Employee> handle(GetAllEmployeesQuery query);
    Employee handle(GetEmployeeByIdQuery query);
    List<Employee> handle(GetEmployeesByMerchantIdQuery query);
}
