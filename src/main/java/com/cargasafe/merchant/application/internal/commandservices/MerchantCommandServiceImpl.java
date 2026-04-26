package com.cargasafe.merchant.application.internal.commandservices;

import com.cargasafe.merchant.domain.exceptions.MerchantNotFoundException;
import com.cargasafe.merchant.domain.exceptions.MerchantRucAlreadyExistsException;
import com.cargasafe.merchant.domain.model.aggregates.Merchant;
import com.cargasafe.merchant.domain.model.commands.AddEmployeeToMerchantCommand;
import com.cargasafe.merchant.domain.model.commands.CreateMerchantCommand;
import com.cargasafe.merchant.domain.model.entities.Employee;
import com.cargasafe.merchant.domain.services.MerchantCommandService;
import com.cargasafe.merchant.infrastructure.persistence.jpa.EmployeeRepository;
import com.cargasafe.merchant.infrastructure.persistence.jpa.MerchantRepository;
import org.springframework.stereotype.Service;

@Service
public class MerchantCommandServiceImpl implements MerchantCommandService {

    private final MerchantRepository merchantRepository;
    private final EmployeeRepository employeeRepository;

    public MerchantCommandServiceImpl(MerchantRepository merchantRepository, EmployeeRepository employeeRepository) {
        this.merchantRepository = merchantRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Merchant handle(CreateMerchantCommand command) {
        if (merchantRepository.existsByRuc(command.ruc())) {
            throw new MerchantRucAlreadyExistsException(command.ruc());
        }
        return merchantRepository.save(new Merchant(command));
    }

    @Override
    public void handle(AddEmployeeToMerchantCommand command) {
        var merchant = merchantRepository.findById(command.merchantId())
                .orElseThrow(() -> new MerchantNotFoundException(command.merchantId()));
        employeeRepository.save(new Employee(merchant, command.userId()));
    }
}
