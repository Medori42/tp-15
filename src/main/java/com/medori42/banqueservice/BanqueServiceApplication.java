package com.medori42.banqueservice;

import com.medori42.banqueservice.entities.Account;
import com.medori42.banqueservice.enums.AccountType;
import com.medori42.banqueservice.repositories.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class BanqueServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BanqueServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(AccountRepository accountRepository) {
        return args -> {
            accountRepository.save(new Account(null, 9000, new Date(), AccountType.CURRENT));
            accountRepository.save(new Account(null, 12000, new Date(), AccountType.SAVINGS));
            accountRepository.save(new Account(null, 5400, new Date(), AccountType.CURRENT));
        };
    }
}
