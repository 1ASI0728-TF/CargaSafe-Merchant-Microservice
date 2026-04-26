package com.cargasafe.merchant.application.internal.queryservices;

import com.cargasafe.merchant.domain.exceptions.EmployeeNotFoundException;
import com.cargasafe.merchant.domain.model.entities.Employee;
import com.cargasafe.merchant.domain.model.queries.GetAllEmployeesQuery;
import com.cargasafe.merchant.domain.model.queries.GetEmployeeByIdQuery;
import com.cargasafe.merchant.domain.model.queries.GetEmployeesByMerchantIdQuery;
import com.cargasafe.merchant.domain.services.EmployeeQueryService;
import com.cargasafe.merchant.infrastructure.persistence.jpa.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeQueryServiceImpl implements EmployeeQueryService {

    private final EmployeeRepository employeeRepository;

    public EmployeeQueryServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> handle(GetAllEmployeesQuery query) {
        return employeeRepository.findAll();
    }

    @Override
    public Employee handle(GetEmployeeByIdQuery query) {
        return employeeRepository.findById(query.id())
                .orElseThrow(() -> new EmployeeNotFoundException(query.id()));
    }

    @Override
    public List<Employee> handle(GetEmployeesByMerchantIdQuery query) {
        return employeeRepository.findByMerchantId(query.id());
    }
}
