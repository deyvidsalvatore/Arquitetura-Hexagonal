package com.deyvidsalvatore.hexagonal.application.ports.out;

import com.deyvidsalvatore.hexagonal.application.core.domain.Customer;

public interface InsertCustomerOutputPort {
    void insert(Customer customer);
}
