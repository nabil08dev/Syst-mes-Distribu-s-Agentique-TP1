package org.example.ebankservice;

import org.example.ebankservice.entities.EbankAccount;
import org.example.ebankservice.service.EbankService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class EbankServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankServiceApplication.class, args);
    }
        @Bean
        CommandLineRunner commandLineRunner(EbankService ebankService){
            return  args -> {
                    for (long i=1 ; i<=3;i++){
                        for (int j = 0; j < 5; j++) {
                            ebankService.save((EbankAccount.builder()
                                    .type(Math.random()>0.5?"current-account":"saving-account")
                                    .balance(1000+Math.random()*6000)
                                    .customerId(i)
                                    .build()));
                        }
                    }
            };
        }

}
