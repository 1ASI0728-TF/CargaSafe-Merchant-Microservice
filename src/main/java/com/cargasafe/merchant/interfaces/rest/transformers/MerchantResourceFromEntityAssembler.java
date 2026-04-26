package com.cargasafe.merchant.interfaces.rest.transformers;

import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import com.cargasafe.merchant.interfaces.rest.resources.MerchantResource;

public final class MerchantResourceFromEntityAssembler {
    public static MerchantResource toResourceFromEntity(Merchant entity) {
        return new MerchantResource(
                entity.getId(),
                entity.getName(),
                entity.getContactEmail(),
                entity.getFiscalAddress(),
                entity.getRuc(),
                entity.isActive());
    }
}
