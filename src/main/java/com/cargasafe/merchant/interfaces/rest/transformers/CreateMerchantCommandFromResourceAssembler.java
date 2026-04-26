package com.cargasafe.merchant.interfaces.rest.transformers;

import com.cargasafe.merchant.domain.model.commands.CreateMerchantCommand;
import com.cargasafe.merchant.interfaces.rest.resources.CreateMerchantResource;

public final class CreateMerchantCommandFromResourceAssembler {
    public static CreateMerchantCommand toCommandFromResource(CreateMerchantResource resource) {
        return new CreateMerchantCommand(
                resource.name(),
                resource.contactEmail(),
                resource.fiscalAddress(),
                resource.ruc());
    }
}
