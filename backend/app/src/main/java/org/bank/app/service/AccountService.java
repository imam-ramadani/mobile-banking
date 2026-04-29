package org.bank.app.service;

import org.bank.app.entity.Account;
import org.bank.app.entity.Transaction;
import org.bank.app.repository.AccountRepository;
import org.bank.app.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository trxRepo;

    public Double getBalance(String username) {
        return accountRepo.findByUsername(username).getBalance();
    }

    public void transfer(String from, String to, Double amount) {

        Account sender = accountRepo.findByUsername(from);
        Account receiver = accountRepo.findByUsername(to);

        if (sender.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        accountRepo.save(sender);
        accountRepo.save(receiver);

        Transaction trx = new Transaction();
        trx.setFromUser(from);
        trx.setToUser(to);
        trx.setAmount(amount);
        trx.setDate(LocalDate.now().toString());

        trxRepo.save(trx);
    }
}
