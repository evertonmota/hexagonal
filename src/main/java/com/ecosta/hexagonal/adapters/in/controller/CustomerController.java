package com.ecosta.hexagonal.adapters.in.controller;

import com.ecosta.hexagonal.adapters.in.controller.mapper.CustomerMapper;
import com.ecosta.hexagonal.adapters.in.controller.request.CustomerRequest;
import com.ecosta.hexagonal.adapters.in.controller.response.CustomerResponse;
import com.ecosta.hexagonal.application.core.domain.Customer;
import com.ecosta.hexagonal.application.ports.in.DeleteCustomByIdInputPort;
import com.ecosta.hexagonal.application.ports.in.FindCustomerByIdInputPort;
import com.ecosta.hexagonal.application.ports.in.InsertCustomerInputPort;
import javax.validation.Valid;

import com.ecosta.hexagonal.application.ports.in.UpdateCustomerInputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    @Autowired
    private InsertCustomerInputPort insertCustomerInputPort;

    @Autowired
    private CustomerMapper customerMapper;

    @Autowired
    private FindCustomerByIdInputPort findCustomerByIdInputPort;

    @Autowired
    private UpdateCustomerInputPort updateCustomerInputPort;

    @Autowired
    private DeleteCustomByIdInputPort deleteCustomByIdInputPort;

    @PostMapping
    public ResponseEntity<Void> insert(@Valid @RequestBody CustomerRequest customerRequest){
        var customer = customerMapper.toCustomer(customerRequest);
        insertCustomerInputPort.insert(customer, customerRequest.getZipCode());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponse> findByID(@PathVariable final String id) {
        var customer = findCustomerByIdInputPort.find(id);
        var customerResponse = customerMapper.toCustomerResponse(customer);
        return ResponseEntity.ok(customerResponse);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Void>update(@PathVariable final String id, @Valid @RequestBody CustomerRequest customerRequest){
        Customer customer =  customerMapper.toCustomer(customerRequest);
        customer.setId(id);
        updateCustomerInputPort.update(customer, customerRequest.getZipCode());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> delete (@PathVariable final String id){
        deleteCustomByIdInputPort.delete(id);
        return  ResponseEntity.noContent().build();

    }
}
