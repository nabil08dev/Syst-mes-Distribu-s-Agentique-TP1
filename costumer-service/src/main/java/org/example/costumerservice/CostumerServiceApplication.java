package org.example.costumerservice;

import org.example.costumerservice.entities.Customer;
import org.example.costumerservice.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.List;
@SpringBootApplication
public class CostumerServiceApplication{

    public static void main(String[] args) {
        SpringApplication.run(CostumerServiceApplication.class, args);
    }


    @Bean
    CommandLineRunner commandLineRunner(CustomerService customerService) {
        return  args -> {
            List<String> names= List.of("mohammed","ali","nabil");
            names.forEach(name->{
                customerService.saveCustomer(Customer.builder().name(name).email(name+"@gmail.com").build());
            });
        };

    }
}
