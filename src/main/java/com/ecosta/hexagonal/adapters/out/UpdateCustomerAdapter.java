package com.ecosta.hexagonal.adapters.out;

import com.ecosta.hexagonal.adapters.out.repository.CustomerRespository;
import com.ecosta.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.ecosta.hexagonal.application.core.domain.Customer;
import com.ecosta.hexagonal.application.ports.out.UpdateCustomerOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UpdateCustomerAdapter implements UpdateCustomerOutputPort {

    @Autowired
    private CustomerRespository customerRespository;

    @Autowired
    private CustomerEntityMapper customerEntityMapper;



    @Override
    public void update(Customer customer) {
        var customerEntity = customerEntityMapper.customerEntity(customer);
        customerRespository.save(customerEntity);
    }
}
