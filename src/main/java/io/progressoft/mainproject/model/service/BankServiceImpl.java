package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.model.repository.BankRepository;
import io.progressoft.mainproject.model.repository.TransferRepository;
import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.repository.entities.TransferEntity;
import io.progressoft.mainproject.model.repository.entities.UserEntity;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.model.service.request.DepositRequest;
import io.progressoft.mainproject.model.service.request.TransferRequest;
import io.progressoft.mainproject.model.service.request.WithdrawRequest;
import io.progressoft.mainproject.utility.validator.BeanValidator;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

@Validated
public class BankServiceImpl implements BankService {
    BankRepository bankRepository;
    TransferRepository transferRepository;

    public BankServiceImpl(BankRepository bankRepository, TransferRepository transferRepository) {
        this.bankRepository = bankRepository;
        this.transferRepository = transferRepository;
    }

    @Override
    public void deposit(@NotNull DepositRequest depositRequest) {
        BeanValidator.validate(depositRequest);
        AccountEntity accountEntity = bankRepository.getAccount(depositRequest.accountNumber());
        accountEntity.setBalance(accountEntity.getBalance().add(depositRequest.amount()));
        bankRepository.updateAccount(accountEntity);
        TransferEntity transferEntity = new TransferEntity(LocalDateTime.now().toString(), "Deposit", depositRequest.amount(), depositRequest.accountNumber(), "N/A");
        transferRepository.record(transferEntity);
    }

    @Override
    public void withdraw(@NotNull WithdrawRequest withdrawRequest) {
        BeanValidator.validate(withdrawRequest);
        AccountEntity accountEntity = bankRepository.getAccount(withdrawRequest.accountNumber());
        if (accountEntity.getBalance().compareTo(withdrawRequest.amount()) < 0) {
            throw new RuntimeException("Can't withdraw! your account does not have enough cash");
        }
        accountEntity.setBalance(accountEntity.getBalance().subtract(withdrawRequest.amount()));
        bankRepository.updateAccount(accountEntity);

        TransferEntity transferEntity = new TransferEntity(LocalDateTime.now().toString(), "Withdraw", withdrawRequest.amount(), "N/A", withdrawRequest.accountNumber());
        transferRepository.record(transferEntity);

    }

    @Override
    public void transfer(@NotNull TransferRequest transferRequest) {
        BeanValidator.validate(transferRequest);
        AccountEntity fromAccount = bankRepository.getAccount(transferRequest.fromAccountNum());
        if (fromAccount.getBalance().compareTo(transferRequest.amount()) < 0) {
            throw new RuntimeException("Your don't have enough balance!");
        }
        AccountEntity toAccount = bankRepository.getAccount(transferRequest.toAccountNum());

        //TODO should add transaction
        fromAccount.setBalance(fromAccount.getBalance().subtract(transferRequest.amount()));
        toAccount.setBalance(toAccount.getBalance().add(transferRequest.amount()));
        bankRepository.updateAccount(fromAccount);
        bankRepository.updateAccount(toAccount);

        TransferEntity transferEntity = new TransferEntity(LocalDateTime.now().toString(), "Transfer", transferRequest.amount(), transferRequest.fromAccountNum(), transferRequest.toAccountNum());
        transferRepository.record(transferEntity);
    }

    public AccountDomain getAccount(String accountNumber){
        AccountEntity accountEntity = bankRepository.getAccount(accountNumber);
        UserEntity userEntity = accountEntity.getUser();
        return new AccountDomain(userEntity,accountEntity.getAccountNumber(),accountEntity.getBalance());
    }

}
