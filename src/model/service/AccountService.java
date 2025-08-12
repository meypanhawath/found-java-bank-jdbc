package model.service;

import model.Account;
import model.repository.AccountRepository;

import java.sql.SQLException;

public class AccountService {

    private final AccountRepository repository;

    public AccountService(AccountRepository repository){
        this.repository = repository;
    }

    public void createAccount(Account account) {
        if (account.getOwnerName().isBlank()) {
            throw new RuntimeException("Owner name is required");
        }
        if (account.getBalance() < 0) {
            throw new RuntimeException("Balance must be positive");
        }

        try{
            repository.createAccount(account);
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public Account findByID(Integer id) {
        try{
            return repository.findByID(id);
        }catch (SQLException e){}

        return new Account();
    }
}
