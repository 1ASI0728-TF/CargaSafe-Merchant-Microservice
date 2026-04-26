package com.cargasafe.merchant.interfaces.rest;

import com.cargasafe.merchant.domain.model.queries.GetAllMerchantsQuery;
import com.cargasafe.merchant.domain.model.queries.GetMerchantByIdQuery;
import com.cargasafe.merchant.domain.services.MerchantCommandService;
import com.cargasafe.merchant.domain.services.MerchantQueryService;
import com.cargasafe.merchant.interfaces.rest.resources.AddEmployeeResource;
import com.cargasafe.merchant.interfaces.rest.resources.CreateMerchantResource;
import com.cargasafe.merchant.interfaces.rest.resources.MerchantResource;
import com.cargasafe.merchant.interfaces.rest.transformers.AddEmployeeToMerchantCommandFromResourceAssembler;
import com.cargasafe.merchant.interfaces.rest.transformers.CreateMerchantCommandFromResourceAssembler;
import com.cargasafe.merchant.interfaces.rest.transformers.MerchantResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@Slf4j
@RestController
@RequestMapping("/api/v1/merchants")
@Tag(name = "Merchants", description = "Endpoint for managing merchants")
public class MerchantController {

    private final MerchantCommandService merchantCommandService;
    private final MerchantQueryService merchantQueryService;

    public MerchantController(MerchantCommandService merchantCommandService, MerchantQueryService merchantQueryService) {
        this.merchantCommandService = merchantCommandService;
        this.merchantQueryService = merchantQueryService;
    }

    @Operation(summary = "Get all merchants")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Merchants returned")
    })
    @GetMapping
    public ResponseEntity<List<MerchantResource>> getAllMerchants() {
        var query = new GetAllMerchantsQuery();
        var resources = merchantQueryService.handle(query).stream()
                .map(MerchantResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }

    @Operation(summary = "Get merchant by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Merchant returned"),
            @ApiResponse(responseCode = "404", description = "Merchant not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<MerchantResource> getMerchantById(@PathVariable Long id) {
        var query = new GetMerchantByIdQuery(id);
        var entity = merchantQueryService.handle(query);
        return ResponseEntity.ok(MerchantResourceFromEntityAssembler.toResourceFromEntity(entity));
    }

    @Operation(summary = "Create merchant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Merchant created"),
            @ApiResponse(responseCode = "409", description = "RUC already exists")
    })
    @PostMapping
    public ResponseEntity<MerchantResource> createMerchant(@RequestBody CreateMerchantResource resource) {
        var command = CreateMerchantCommandFromResourceAssembler.toCommandFromResource(resource);
        var entity = merchantCommandService.handle(command);
        return new ResponseEntity<>(MerchantResourceFromEntityAssembler.toResourceFromEntity(entity), CREATED);
    }

    @Operation(summary = "Add employee to merchant")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Employee added"),
            @ApiResponse(responseCode = "404", description = "Merchant not found")
    })
    @PostMapping("/{id}/employee")
    public ResponseEntity<Void> addEmployeeToMerchant(@PathVariable Long id, @RequestBody AddEmployeeResource resource) {
        var command = AddEmployeeToMerchantCommandFromResourceAssembler.toCommandFromResource(id, resource);
        merchantCommandService.handle(command);
        return new ResponseEntity<>(CREATED);
    }
}
