package com.cargasafe.merchant.interfaces.rest.transformers;

import com.cargasafe.merchant.domain.model.entities.Employee;
import com.cargasafe.merchant.interfaces.rest.resources.EmployeeResource;

public final class EmployeeResourceFromEntityAssembler {
    public static EmployeeResource toResourceFromEntity(Employee entity) {
        return new EmployeeResource(entity.getId(), entity.getMerchant().getId(), entity.getUserId().asLong());
    }
}
