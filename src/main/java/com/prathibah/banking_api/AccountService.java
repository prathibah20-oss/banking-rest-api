package com.prathibah.banking_api;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository repo;

    public AccountService(AccountRepository repo) {
        this.repo = repo;
    }

    public Account createAccount(Account account) {
        if (account.getBalance() == null || account.getBalance() < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        return repo.save(account);
    }

    public List<Account> getAllAccounts() {
        return repo.findAll();
    }

    public Account getAccount(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found: " + id));
    }

    @Transactional
    public String transfer(Long fromId, Long toId, Double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }
        Account sender = getAccount(fromId);
        Account receiver = getAccount(toId);

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        repo.save(sender);
        repo.save(receiver);
        return "Transferred " + amount + " from " + sender.getHolderName() + " to " + receiver.getHolderName();
    }
}