package ma.fs.bankservice.web;

import ma.fs.bankservice.entities.AccountType;
import ma.fs.bankservice.entities.BankAccount;
import ma.fs.bankservice.repositories.BankAccountRepository;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Controller
public class BankAccountGraphQLController {

    private final BankAccountRepository bankAccountRepository;

    public BankAccountGraphQLController(BankAccountRepository bankAccountRepository) {
        this.bankAccountRepository = bankAccountRepository;
    }

    @QueryMapping
    public List<BankAccount> accountsList() {
        return bankAccountRepository.findAll();
    }

    @QueryMapping
    public BankAccount accountById(@Argument String id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @MutationMapping
    public BankAccount addAccount(@Argument BankAccountInput bankAccount) {
        BankAccount account = BankAccount.builder()
                .id(UUID.randomUUID().toString())
                .balance(bankAccount.balance())
                .createdAt(LocalDateTime.now())
                .currency(bankAccount.currency())
                .type(AccountType.valueOf(bankAccount.type()))
                .build();

        return bankAccountRepository.save(account);
    }

    public record BankAccountInput(
            Double balance,
            String currency,
            String type
    ) {
    }
}