package org.bank.app.controller;

import org.bank.app.entity.Account;
import org.bank.app.entity.Transaction;
import org.bank.app.repository.AccountRepository;
import org.bank.app.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountController {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository trxRepo;

    @GetMapping("/balance/{username}")
    public Double getBalance(@PathVariable String username) {
        return accountRepo.findByUsername(username).getBalance();
    }

    @PostMapping("/transfer")
    public String transfer(@RequestParam String from,
                           @RequestParam String to,
                           @RequestParam Double amount) {

        Account sender = accountRepo.findByUsername(from);
        Account receiver = accountRepo.findByUsername(to);

        if (sender.getBalance() < amount) {
            return "Insufficient balance";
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

        return "Transfer success";
    }

    @GetMapping("/transactions/{username}")
    public List<Transaction> history(@PathVariable String username) {
        return trxRepo.findAll();
    }
}