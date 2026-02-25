package com.ecosta.hexagonal.config;

import com.ecosta.hexagonal.adapters.in.controller.request.CustomerRequest;

public class Main {

    public static void main(String[] args) {
        CustomerRequest req = new CustomerRequest();
        req.setName("Everton");
        req.setCpf("12345678900");
        req.setZipCode("12345-678");

        System.out.println(req.getName());
        System.out.println(req.getCpf());
        System.out.println(req.getZipCode());
    }
}
