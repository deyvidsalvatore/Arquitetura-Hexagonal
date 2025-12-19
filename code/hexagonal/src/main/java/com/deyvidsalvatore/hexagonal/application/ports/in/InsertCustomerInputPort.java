package com.deyvidsalvatore.hexagonal.application.ports.in;

import com.deyvidsalvatore.hexagonal.application.core.domain.Customer;

public interface InsertCustomerInputPort {
    void insert(Customer customer, String zipCode);
}
