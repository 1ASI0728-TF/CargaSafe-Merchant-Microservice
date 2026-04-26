package com.cargasafe.merchant.domain.model.entities;

import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import com.cargasafe.merchant.domain.model.valueobjects.UserId;
import com.cargasafe.merchant.shared.domain.model.entities.AuditableModel;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
@Entity
public class Employee extends AuditableModel {

    @ManyToOne
    @NotNull
    @JoinColumn(name = "merchant_id", referencedColumnName = "id", nullable = false)
    private Merchant merchant;

    @NotNull
    private UserId userId;

    public Employee(Merchant merchant, UserId userId) {
        this.merchant = merchant;
        this.userId = userId;
    }

    protected Employee() {
    }
}
