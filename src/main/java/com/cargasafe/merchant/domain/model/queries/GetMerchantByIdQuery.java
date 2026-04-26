package com.cargasafe.merchant.domain.model.queries;

import com.cargasafe.merchant.shared.domain.model.validation.Preconditions;

public record GetMerchantByIdQuery(Long id) {
    public GetMerchantByIdQuery {
        Preconditions.requireNonNull(id, "ID");
    }
}
