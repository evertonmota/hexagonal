package com.ecosta.hexagonal.adapters.in.controller.response;

import com.ecosta.hexagonal.adapters.out.client.response.AddressResponse;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class CustomerResponse {

    private String name;
    private AddressResponse address;
    private String cpf;
    private Boolean validCpf;
}
