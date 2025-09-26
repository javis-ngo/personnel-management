package com.concentrix.hiringdata.config;

import com.concentrix.hiringdata.model.Account;
import com.concentrix.hiringdata.repository.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initAdminUser(AccountRepository accountRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String adminEid = "admin";
            if (accountRepository.findById(adminEid).isEmpty()) {
                Account admin = Account.builder()
                        .eid(adminEid)
                        .email("admin_ams@concentrix.com")
                        .password(passwordEncoder.encode("Adm1n@1234"))
                        .role(com.concentrix.hiringdata.enums.Role.ADMIN)
                        .isActive(true)
                        .build();
                accountRepository.save(admin);
            }
        };
    }
}
