package com.cargasafe.merchant.domain.services;

import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import com.cargasafe.merchant.domain.model.commands.AddEmployeeToMerchantCommand;
import com.cargasafe.merchant.domain.model.commands.CreateMerchantCommand;

public interface MerchantCommandService {
    Merchant handle(CreateMerchantCommand command);
    void handle(AddEmployeeToMerchantCommand command);
}
