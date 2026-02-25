package com.ecosta.hexagonal.application.core.usecase;

import com.ecosta.hexagonal.application.ports.in.DeleteCustomByIdInputPort;
import com.ecosta.hexagonal.application.ports.out.DeleteCustomerByIdOutputPort;
import com.ecosta.hexagonal.application.ports.out.FindCustomerByIdOutputPort;

public class DeleteCustomerByIdUseCase  implements DeleteCustomByIdInputPort {

    private final FindCustomerByIdOutputPort findCustomerByIdOutputPort;

    private final DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort;

    public DeleteCustomerByIdUseCase(FindCustomerByIdOutputPort findCustomerByIdOutputPort, DeleteCustomerByIdOutputPort deleteCustomerByIdOutputPort) {
        this.findCustomerByIdOutputPort = findCustomerByIdOutputPort;
        this.deleteCustomerByIdOutputPort = deleteCustomerByIdOutputPort;
    }

    @Override
    public void delete (String id){
        findCustomerByIdOutputPort.find(id);
        deleteCustomerByIdOutputPort.delete(id);

    }
}
