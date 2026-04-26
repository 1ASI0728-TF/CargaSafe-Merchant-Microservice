package com.cargasafe.merchant.interfaces.rest.transformers;

import com.cargasafe.merchant.domain.model.commands.AddEmployeeToMerchantCommand;
import com.cargasafe.merchant.domain.model.valueobjects.UserId;
import com.cargasafe.merchant.interfaces.rest.resources.AddEmployeeResource;

public final class AddEmployeeToMerchantCommandFromResourceAssembler {
    public static AddEmployeeToMerchantCommand toCommandFromResource(Long merchantId, AddEmployeeResource resource) {
        return new AddEmployeeToMerchantCommand(merchantId, new UserId(resource.userId()));
    }
}
