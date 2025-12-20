package com.deyvidsalvatore.hexagonal.config;

import com.deyvidsalvatore.hexagonal.adapters.out.FindAddressByZipCodeAdapter;
import com.deyvidsalvatore.hexagonal.adapters.out.InsertCustomerAdapter;
import com.deyvidsalvatore.hexagonal.adapters.out.SendCpfValidationAdapter;
import com.deyvidsalvatore.hexagonal.application.core.usecase.InsertCustomerUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InsertCustomerConfig {

    @Bean
    public InsertCustomerUseCase insertCustomerUseCase(
            FindAddressByZipCodeAdapter findAddressByZipCodeAdapter,
            InsertCustomerAdapter insertCustomerAdapter,
            SendCpfValidationAdapter sendCpfValidationAdapter
    ) {
        System.out.println("Iniciando InsertCustomerUseCase...");
        return new InsertCustomerUseCase(findAddressByZipCodeAdapter, insertCustomerAdapter, sendCpfValidationAdapter);
    }
}
