package com.ecosta.hexagonal.config;

import com.ecosta.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.ecosta.hexagonal.adapters.out.InsertCustomerAdapter;
import com.ecosta.hexagonal.adapters.out.SendCpfValidationAdapter;
import com.ecosta.hexagonal.application.core.usecase.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InsertCustomerConfig {

    @Bean
    public InsertCustomerUseCase insertCustomerUseCase(
        FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
                InsertCustomerAdapter insertCustomerAdapter,
        SendCpfValidationAdapter sendCpfValidationAdapter

    ){
        return new InsertCustomerUseCase(findAddressByZipCodeAdapter, insertCustomerAdapter,sendCpfValidationAdapter);
    }

}
