package com.cargasafe.merchant.application.internal.queryservices;

import com.cargasafe.merchant.domain.exceptions.MerchantNotFoundException;
import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import com.cargasafe.merchant.domain.model.queries.GetAllMerchantsQuery;
import com.cargasafe.merchant.domain.model.queries.GetMerchantByIdQuery;
import com.cargasafe.merchant.domain.services.MerchantQueryService;
import com.cargasafe.merchant.infrastructure.persistence.jpa.MerchantRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MerchantQueryServiceImpl implements MerchantQueryService {

    private final MerchantRepository merchantRepository;

    public MerchantQueryServiceImpl(MerchantRepository merchantRepository) {
        this.merchantRepository = merchantRepository;
    }

    @Override
    public List<Merchant> handle(GetAllMerchantsQuery query) {
        return merchantRepository.findAll();
    }

    @Override
    public Merchant handle(GetMerchantByIdQuery query) {
        return merchantRepository.findById(query.id())
                .orElseThrow(() -> new MerchantNotFoundException(query.id()));
    }
}
