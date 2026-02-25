package com.ecosta.hexagonal.application.ports.out;

import com.ecosta.hexagonal.application.core.domain.Customer;

import java.util.Optional;

public interface FindCustomerByIdOutputPort {

    Optional<Customer> find (String id);
}
