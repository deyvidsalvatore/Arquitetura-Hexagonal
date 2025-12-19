package com.deyvidsalvatore.hexagonal.adapters.out;

import com.deyvidsalvatore.hexagonal.adapters.out.repository.CustomerRepository;
import com.deyvidsalvatore.hexagonal.adapters.out.repository.mapper.CustomerEntityMapper;
import com.deyvidsalvatore.hexagonal.application.core.domain.Customer;
import com.deyvidsalvatore.hexagonal.application.ports.out.InsertCustomerOutputPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InsertCustomerAdapter implements InsertCustomerOutputPort {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerEntityMapper customerEntityMapper;

    @Override
    public void insert(Customer customer) {
        var customerEntity = customerEntityMapper.toCustomerEntity(customer);
        customerRepository.save(customerEntity);
    }
}
