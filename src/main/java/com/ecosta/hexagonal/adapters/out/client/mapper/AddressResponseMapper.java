package com.ecosta.hexagonal.adapters.out.client.mapper;

import com.ecosta.hexagonal.adapters.out.client.response.AddressResponse;
import com.ecosta.hexagonal.application.core.domain.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressResponseMapper {

    Address toAdrres (AddressResponse addressResponse);
}
