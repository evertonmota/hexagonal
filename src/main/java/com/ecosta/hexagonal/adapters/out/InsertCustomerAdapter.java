package com.ecosta.hexagonal.adapters.out;

import com.ecosta.hexagonal.adapters.out.repository.CustomerRespository;
import com.ecosta.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.ecosta.hexagonal.application.core.domain.Customer;
import com.ecosta.hexagonal.application.ports.out.InsertCustomerOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InsertCustomerAdapter implements InsertCustomerOutputPort {

    @Autowired
    private CustomerRespository customerRespository;

    @Autowired
    private CustomerEntityMapper customerEntityMapper;

    @Override
    public void insert(Customer customer) {

        var customerEntity = customerEntityMapper.customerEntity(customer);

        customerRespository.save(customerEntity);
    }
}
