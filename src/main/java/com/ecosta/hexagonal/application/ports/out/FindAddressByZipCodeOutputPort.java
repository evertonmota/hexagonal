package com.ecosta.hexagonal.application.ports.out;

import com.ecosta.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {

    Address find(String zipCode);
}
