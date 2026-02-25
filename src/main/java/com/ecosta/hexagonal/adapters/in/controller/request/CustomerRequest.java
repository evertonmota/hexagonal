package com.ecosta.hexagonal.adapters.in.controller.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CustomerRequest {


    @NonNull
    private String name;

    @NonNull
    private String cpf;

    @NonNull
    private String zipCode;
}
