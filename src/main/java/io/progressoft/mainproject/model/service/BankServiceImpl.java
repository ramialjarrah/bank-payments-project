package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.model.repository.BankRepository;
import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.service.request.DepositRequest;
import io.progressoft.mainproject.model.service.request.TransferRequest;
import io.progressoft.mainproject.model.service.request.WithdrawRequest;
import io.progressoft.mainproject.validator.BeanValidator;

public class BankServiceImpl implements BankService {
    BankRepository bankRepository;

    public BankServiceImpl(BankRepository bankRepository) {
        this.bankRepository = bankRepository;
    }

    @Override
    public void deposit(DepositRequest depositRequest) {

        BeanValidator.validate(depositRequest);
        AccountEntity accountEntity = bankRepository.getAccount(depositRequest.accountNumber());
        accountEntity.setBalance(accountEntity.getBalance().add(depositRequest.amount()));
        bankRepository.updateAccount(accountEntity);
    }

    @Override
    public void withdraw(WithdrawRequest withdrawRequest) {

        BeanValidator.validate(withdrawRequest);
        AccountEntity accountEntity = bankRepository.getAccount(withdrawRequest.accountNumber());
        if (accountEntity.getBalance().compareTo(withdrawRequest.amount()) < 0) {
            throw new RuntimeException("Can't withdraw! your account does not have enough cash");
        }
        accountEntity.setBalance(accountEntity.getBalance().subtract(withdrawRequest.amount()));
        bankRepository.updateAccount(accountEntity);
    }

    @Override
    public void transfer(TransferRequest transferRequest) {
        BeanValidator.validate(transferRequest);
        AccountEntity fromAccount = bankRepository.getAccount(transferRequest.fromAccountNum());
        if (fromAccount.getBalance().compareTo(transferRequest.amount()) < 0) {
            throw new RuntimeException("Your don't have enough balance!");
        }
        AccountEntity toAccount = bankRepository.getAccount(transferRequest.toAccountNum());

        //TODO should add transaction
        fromAccount.setBalance(fromAccount.getBalance().subtract(transferRequest.amount()));
        toAccount.setBalance(toAccount.getBalance().add(transferRequest.amount()));
    }
}
