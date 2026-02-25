package com.ecosta.hexagonal.application.ports.out;

import com.ecosta.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerOutputPort {

    void update (Customer customer);
}
