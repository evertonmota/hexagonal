package com.ecosta.hexagonal.adapters.out;

import com.ecosta.hexagonal.adapters.out.repository.CustomerRespository;
import com.ecosta.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.ecosta.hexagonal.application.core.domain.Customer;
import com.ecosta.hexagonal.application.ports.out.FindCustomerByIdOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class FindCustomerByIdAdapter implements FindCustomerByIdOutputPort {

    @Autowired
    private CustomerRespository customerRespository;

    @Autowired
    private CustomerEntityMapper customerEntityMapper;

    @Override
    public Optional<Customer> find(String id) {
        var customerEntity = customerRespository.findById(id);
        return  customerEntity.map( entity -> customerEntityMapper.toCustomer(entity));
    }
}
