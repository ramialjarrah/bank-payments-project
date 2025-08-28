package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.model.service.request.DepositRequest;
import io.progressoft.mainproject.model.service.request.TransferRequest;
import io.progressoft.mainproject.model.service.request.WithdrawRequest;

public interface BankService {
    void deposit(DepositRequest depositRequest);

    void withdraw(WithdrawRequest withdrawRequest);

    void transfer(TransferRequest transferRequest);

    AccountDomain getAccount(String accountNumber);

}
