package com.deyvidsalvatore.hexagonal.application.ports.in;

import com.deyvidsalvatore.hexagonal.application.core.domain.Customer;

public interface UpdateCustomerInputPort {
    void update(Customer customer, String zipCode);
}
