package com.deyvidsalvatore.hexagonal.adapters.out;

import com.deyvidsalvatore.hexagonal.adapters.out.client.FindAddressByZipCodeClient;
import com.deyvidsalvatore.hexagonal.adapters.out.client.mapper.AddressResponseMapper;
import com.deyvidsalvatore.hexagonal.application.core.domain.Address;
import com.deyvidsalvatore.hexagonal.application.ports.out.FindAddressByZipCodeOutputPort;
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
        var addressResponse = findAddressByZipCodeClient.find(zipCode);
        return addressResponseMapper.toAddress(addressResponse);
    }
}
