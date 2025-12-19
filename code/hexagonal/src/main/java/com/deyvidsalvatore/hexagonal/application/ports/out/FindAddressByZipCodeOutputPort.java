package com.deyvidsalvatore.hexagonal.application.ports.out;

import com.deyvidsalvatore.hexagonal.application.core.domain.Address;

public interface FindAddressByZipCodeOutputPort {
    Address find(String zipCode);
}
