package com.ecosta.hexagonal.adapters.out.repository.mapper;

import com.ecosta.hexagonal.adapters.out.repository.entity.CustomerEntity;
import com.ecosta.hexagonal.application.core.domain.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel= "spring")
public interface CustomerEntityMapper {

    CustomerEntity customerEntity(Customer customer);

    Customer toCustomer (CustomerEntity customerEntity);
}
