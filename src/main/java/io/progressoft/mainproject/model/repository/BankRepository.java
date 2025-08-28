package io.progressoft.mainproject.model.repository;

import io.progressoft.mainproject.model.repository.entities.AccountEntity;

public interface BankRepository {
    void addAccount(AccountEntity accountEntity);

    void deleteAccount(String accountNumber);

    AccountEntity getAccount(String accountNumber);

    void updateAccount(AccountEntity accountEntity);

}
