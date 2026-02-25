package com.ecosta.hexagonal.adapters.out;

import com.ecosta.hexagonal.adapters.out.client.FindAddressByZipCodeClient;
import com.ecosta.hexagonal.adapters.out.client.mapper.AddressResponseMapper;
import com.ecosta.hexagonal.application.core.domain.Address;
import com.ecosta.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FindAddressByZipCodeAdapter implements FindAddressByZipCodeOutputPort {

    @Autowired
    private FindAddressByZipCodeClient findAddressByZipCodeClient;

    @Autowired
    private AddressResponseMapper addressResponseMapper;

    @Override
    public Address find(String zipCode) {

        // O Método retorna um Address e nao um AddressResponse neste caso teremos que criar um Mapper.
        // Com isso finalizamos a criação do osso Adapter de Busca de Endereço por CEP.
        var addressResponse = findAddressByZipCodeClient.find(zipCode);
        return addressResponseMapper.toAdrres(addressResponse);
    }
}
