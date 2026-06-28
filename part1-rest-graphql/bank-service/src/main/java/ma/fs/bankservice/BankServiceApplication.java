package ma.fs.bankservice;

import ma.fs.bankservice.entities.AccountType;
import ma.fs.bankservice.entities.BankAccount;
import ma.fs.bankservice.repositories.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;
import java.util.UUID;

@SpringBootApplication
public class BankServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(BankAccountRepository bankAccountRepository) {
        return args -> {
            bankAccountRepository.save(BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .balance(9000)
                    .createdAt(LocalDateTime.now())
                    .currency("MAD")
                    .type(AccountType.CURRENT_ACCOUNT)
                    .build());

            bankAccountRepository.save(BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .balance(15000)
                    .createdAt(LocalDateTime.now())
                    .currency("MAD")
                    .type(AccountType.SAVING_ACCOUNT)
                    .build());

            bankAccountRepository.save(BankAccount.builder()
                    .id(UUID.randomUUID().toString())
                    .balance(7000)
                    .createdAt(LocalDateTime.now())
                    .currency("EUR")
                    .type(AccountType.CURRENT_ACCOUNT)
                    .build());
        };
    }
}