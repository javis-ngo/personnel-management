package com.concentrix.hiringdata.config;

import com.concentrix.hiringdata.entity.Account;
import com.concentrix.hiringdata.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initAdminUser(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            Optional<Account> byEmail = accountRepository.findByEmail("admin@concentrix.com");
            if (byEmail.isEmpty()) {
                Account admin = Account.builder()
                        .email("admin@concentrix.com")
                        .username("admin")
                        .password(passwordEncoder.encode("Admin@1234"))
                        .role(com.concentrix.hiringdata.enums.Role.ADMIN)
                        .isActive(true)
                        .build();
                accountRepository.save(admin);
            }
        };
    }
}
