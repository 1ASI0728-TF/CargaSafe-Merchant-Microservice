package com.cargasafe.merchant.domain.services;

import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import com.cargasafe.merchant.domain.model.queries.GetAllMerchantsQuery;
import com.cargasafe.merchant.domain.model.queries.GetMerchantByIdQuery;

import java.util.List;

public interface MerchantQueryService {
    List<Merchant> handle(GetAllMerchantsQuery query);
    Merchant handle(GetMerchantByIdQuery query);
}
