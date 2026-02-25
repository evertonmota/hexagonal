package com.ecosta.hexagonal.application.core.usecase;

import com.ecosta.hexagonal.application.core.domain.Customer;
import com.ecosta.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.ecosta.hexagonal.application.ports.out.FindCustomerByIdOutputPort;

//@Component
public class FindCustomerByIdUseCase implements FindCustomerByIdInputPort {

    private final FindCustomerByIdOutputPort findCustomerByIdOutputPort;

    public FindCustomerByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort) {
        this.findCustomerByIdOutputPort = findCustomerByIdOutputPort;
    }

    @Override
    public Customer find(String id) {
        return findCustomerByIdOutputPort.find(id)
                .orElseThrow(() -> new RuntimeException("Customer not found."));
    }
}
