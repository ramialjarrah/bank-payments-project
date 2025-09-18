package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.dto.request.DepositRequest;
import io.progressoft.mainproject.dto.request.TransferRequest;
import io.progressoft.mainproject.dto.request.WithdrawRequest;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.model.service.domain.TransferDomain;
import io.progressoft.mainproject.utility.validator.BeanValidator;
import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;

@Validated
@Service
public class BankServiceImpl implements BankService {
    TransferService transferService;
    private final AccountService accountService;

    public BankServiceImpl(TransferService transferService, AccountService accountService) {
        this.transferService = transferService;
        this.accountService = accountService;
    }

    @Override
    @Transactional
    public void deposit(@NotNull DepositRequest depositRequest) {
        BeanValidator.validate(depositRequest);
        AccountDomain accountDomain = accountService.findByAccountNumber(depositRequest.accountNumber());
        accountDomain.setBalance(accountDomain.getBalance().add(depositRequest.amount()));
        accountService.updateAccount(accountDomain);
        TransferDomain transferDomain = new TransferDomain(LocalDateTime.now().toString(), "Deposit", depositRequest.amount(), depositRequest.accountNumber(), "N/A");
        transferService.record(transferDomain);
    }

    @Override
    @Transactional
    public void withdraw(@NotNull WithdrawRequest withdrawRequest) {
        BeanValidator.validate(withdrawRequest);
        AccountDomain accountDomain = accountService.findByAccountNumber(withdrawRequest.accountNumber());
        if (accountDomain.getBalance().compareTo(withdrawRequest.amount()) < 0) {
            throw new RuntimeException("Can't withdraw! your account does not have enough cash");
        }
        accountDomain.setBalance(accountDomain.getBalance().subtract(withdrawRequest.amount()));
        accountService.updateAccount(accountDomain);
        TransferDomain transferDomain = new TransferDomain(LocalDateTime.now().toString(), "Withdraw", withdrawRequest.amount(), "N/A", withdrawRequest.accountNumber());
        transferService.record(transferDomain);
    }

    @Override
    @Transactional
    public void transfer(@NotNull TransferRequest transferRequest) {
        BeanValidator.validate(transferRequest);
        AccountDomain fromAccount = accountService.findByAccountNumber(transferRequest.fromAccountNum());
        if (fromAccount.getBalance().compareTo(transferRequest.amount()) < 0) {
            throw new RuntimeException("Your don't have enough balance!");
        }
        AccountDomain toAccount = accountService.findByAccountNumber(transferRequest.toAccountNum());
        fromAccount.setBalance(fromAccount.getBalance().subtract(transferRequest.amount()));
        toAccount.setBalance(toAccount.getBalance().add(transferRequest.amount()));
        accountService.updateAccount(fromAccount);
        accountService.updateAccount(toAccount);
        TransferDomain transferDomain = new TransferDomain(LocalDateTime.now().toString(), "Transfer", transferRequest.amount(), transferRequest.fromAccountNum(), transferRequest.toAccountNum());
        transferService.record(transferDomain);
    }

}
