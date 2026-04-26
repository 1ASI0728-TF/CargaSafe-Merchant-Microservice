package com.cargasafe.merchant.domain.model.commands;

import com.cargasafe.merchant.domain.model.valueobjects.UserId;

public record AddEmployeeToMerchantCommand(Long merchantId, UserId userId) {
}
