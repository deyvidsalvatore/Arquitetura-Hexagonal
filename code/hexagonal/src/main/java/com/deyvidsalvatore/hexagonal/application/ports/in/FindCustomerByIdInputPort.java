package com.deyvidsalvatore.hexagonal.application.ports.in;

import com.deyvidsalvatore.hexagonal.application.core.domain.Customer;

public interface FindCustomerByIdInputPort {
    Customer find(String id);
}
