package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.model.service.domain.AccountDomain;
import jakarta.validation.constraints.NotNull;


public interface AccountService {
    void addAccount(@NotNull AccountDomain accountDomain);
    void deleteAccount(String accountNumber);
    AccountDomain findByAccountNumber(String accountNumber);
    void updateAccount(AccountDomain accountDomain);
}
