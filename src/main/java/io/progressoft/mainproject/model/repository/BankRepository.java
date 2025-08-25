package io.progressoft.mainproject.model.repository;

import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.repository.entities.UserEntity;

import java.util.List;

public interface BankRepository {
    void addAccount(AccountEntity accountEntity);

    void deleteAccount(String accountNumber);

    AccountEntity getAccount(String accountNumber);

    void updateAccount(AccountEntity accountEntity);

    List<UserEntity> getAllUsers();
}
