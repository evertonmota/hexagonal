package com.ecosta.hexagonal.config;

import com.ecosta.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.ecosta.hexagonal.adapters.out.FindCustomerByIdAdapter;
import com.ecosta.hexagonal.adapters.out.InsertCustomerAdapter;
import com.ecosta.hexagonal.application.core.usecase.FindCustomerByIdUseCase;
import com.ecosta.hexagonal.application.core.usecase.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FindCustomerByIdConfig {

    @Bean
    public FindCustomerByIdUseCase findCustomerByIdUseCase(
        FindCustomerByIdAdapter findCustomerByIdAdapter
    ){
        return new FindCustomerByIdUseCase(findCustomerByIdAdapter);
    }

}
