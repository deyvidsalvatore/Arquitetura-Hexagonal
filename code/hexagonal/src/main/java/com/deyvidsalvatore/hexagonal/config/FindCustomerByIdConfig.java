package com.deyvidsalvatore.hexagonal.config;

import com.deyvidsalvatore.hexagonal.adapters.out.FindCustomerByIdAdapter;
import com.deyvidsalvatore.hexagonal.application.core.usecase.FindCustomerByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FindCustomerByIdConfig {

   @Bean
   public FindCustomerByIdUseCase findCustomerByIdUseCase(
           FindCustomerByIdAdapter findCustomerByIdAdapter
   ) {
       return new FindCustomerByIdUseCase(findCustomerByIdAdapter);
   }

}
