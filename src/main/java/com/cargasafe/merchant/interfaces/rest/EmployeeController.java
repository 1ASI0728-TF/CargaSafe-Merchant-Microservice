package com.cargasafe.merchant.interfaces.rest;

import com.cargasafe.merchant.domain.model.queries.GetAllEmployeesQuery;
import com.cargasafe.merchant.domain.model.queries.GetEmployeeByIdQuery;
import com.cargasafe.merchant.domain.model.queries.GetEmployeesByMerchantIdQuery;
import com.cargasafe.merchant.domain.services.EmployeeQueryService;
import com.cargasafe.merchant.interfaces.rest.resources.EmployeeResource;
import com.cargasafe.merchant.interfaces.rest.transformers.EmployeeResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/v1/employees")
@Tag(name = "Employees", description = "Endpoint for managing employees")
public class EmployeeController {

    private final EmployeeQueryService employeeQueryService;

    public EmployeeController(EmployeeQueryService employeeQueryService) {
        this.employeeQueryService = employeeQueryService;
    }

    @Operation(summary = "Get all employees")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employees returned")
    })
    @GetMapping
    public ResponseEntity<List<EmployeeResource>> getAllEmployees() {
        var query = new GetAllEmployeesQuery();
        var resources = employeeQueryService.handle(query).stream()
                .map(EmployeeResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }

    @Operation(summary = "Get employee by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee returned"),
            @ApiResponse(responseCode = "404", description = "Employee not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResource> getEmployeeById(@PathVariable Long id) {
        var query = new GetEmployeeByIdQuery(id);
        var entity = employeeQueryService.handle(query);
        return ResponseEntity.ok(EmployeeResourceFromEntityAssembler.toResourceFromEntity(entity));
    }

    @Operation(summary = "Get employees by merchant ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employees returned")
    })
    @GetMapping("/merchants/{merchantId}")
    public ResponseEntity<List<EmployeeResource>> getEmployeesByMerchantId(@PathVariable Long merchantId) {
        var query = new GetEmployeesByMerchantIdQuery(merchantId);
        var resources = employeeQueryService.handle(query).stream()
                .map(EmployeeResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
