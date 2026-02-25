package com.ecosta.hexagonal.config;

import com.ecosta.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.ecosta.hexagonal.adapters.out.UpdateCustomerAdapter;
import com.ecosta.hexagonal.application.core.usecase.UpdateCustomerUseCase;
import com.ecosta.hexagonal.application.ports.out.FindCustomerByIdOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UpdateCustomerConfig {

    @Bean
    public UpdateCustomerUseCase updateCustomerUseCase(
            FindCustomerByIdOutputPort findCustomerByIdOutputPort,
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
            UpdateCustomerAdapter updateCustomerAdapter
    ) {
        return new UpdateCustomerUseCase(findCustomerByIdOutputPort, findAddressByZipCodeAdapter, updateCustomerAdapter);
    }
}
