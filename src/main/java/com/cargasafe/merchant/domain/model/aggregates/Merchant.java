package com.cargasafe.merchant.domain.model.aggregates;

import com.cargasafe.merchant.domain.model.commands.CreateMerchantCommand;
import com.cargasafe.merchant.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Entity;
import lombok.Getter;

@Getter
@Entity
public class Merchant extends AuditableAbstractAggregateRoot<Merchant> {

    private String name;
    private String contactEmail;
    private String fiscalAddress;
    private String ruc;
    private boolean isActive;

    protected Merchant() {
    }

    public Merchant(CreateMerchantCommand command) {
        this.name = command.name();
        this.contactEmail = command.contactEmail();
        this.fiscalAddress = command.fiscalAddress();
        this.ruc = command.ruc();
        this.isActive = false;
    }
}
