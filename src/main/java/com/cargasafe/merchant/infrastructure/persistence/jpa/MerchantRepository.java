package com.cargasafe.merchant.infrastructure.persistence.jpa;

import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    boolean existsByRuc(String ruc);
}
