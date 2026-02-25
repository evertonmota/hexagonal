package com.ecosta.hexagonal.application.ports.out;

public interface SendCpfForValidationOutputPort {
    void send(String cpd);
}
