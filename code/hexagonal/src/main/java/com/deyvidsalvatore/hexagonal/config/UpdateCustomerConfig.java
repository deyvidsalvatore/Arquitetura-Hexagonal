package com.deyvidsalvatore.hexagonal.config;

import com.deyvidsalvatore.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.deyvidsalvatore.hexagonal.adapters.out.UpdateCustomerAdapter;
import com.deyvidsalvatore.hexagonal.application.core.usecase.FindCustomerByIdUseCase;
import com.deyvidsalvatore.hexagonal.application.core.usecase.UpdateCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UpdateCustomerConfig {

    @Bean
    public UpdateCustomerUseCase updateCustomerUseCase(
            FindCustomerByIdUseCase findCustomerByIdUseCase,
            FindAddressByZipCodeAdapter  findAddressByZipCodeAdapter,
            UpdateCustomerAdapter updateCustomerAdapter
    ) {
        return new UpdateCustomerUseCase(findCustomerByIdUseCase, findAddressByZipCodeAdapter, updateCustomerAdapter);
    }
}
