package com.ecosta.hexagonal.adapters.in.consumer;

import com.ecosta.hexagonal.adapters.in.consumer.mapper.CustomerMessageMapper;
import com.ecosta.hexagonal.adapters.in.consumer.message.CustomerMessage;
import com.ecosta.hexagonal.application.ports.in.UpdateCustomerInputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class ReceiveValidatedCpfConsumer {

    @Autowired
    private UpdateCustomerInputPort updateCustomerInputPort;

    @Autowired
    private CustomerMessageMapper customerMessageMapper;

    @KafkaListener(topics = "tp-cpf-validated", groupId = "ecosta")
    public void receiver(CustomerMessage customerMessage){

        var customer = customerMessageMapper.toCustomer(customerMessage);
        updateCustomerInputPort.update(customer, customerMessage.getZipCode());
    }
}
