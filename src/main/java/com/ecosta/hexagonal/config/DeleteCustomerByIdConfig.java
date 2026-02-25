package com.ecosta.hexagonal.config;

import com.ecosta.hexagonal.adapters.out.DeleteCustomerByIdAdapter;
import com.ecosta.hexagonal.application.core.usecase.DeleteCustomerByIdUseCase;
import com.ecosta.hexagonal.application.ports.out.FindCustomerByIdOutputPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DeleteCustomerByIdConfig {

    @Bean
    public DeleteCustomerByIdUseCase deleteCustomerByIdUseCase(
            FindCustomerByIdOutputPort findCustomerByIdOutputPort,
            DeleteCustomerByIdAdapter deleteCustomerByIdAdapter
    ) {
        return new DeleteCustomerByIdUseCase(findCustomerByIdOutputPort, deleteCustomerByIdAdapter);
    }
}
