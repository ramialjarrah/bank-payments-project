package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.dto.request.DepositRequest;
import io.progressoft.mainproject.dto.request.TransferRequest;
import io.progressoft.mainproject.dto.request.WithdrawRequest;
import jakarta.validation.constraints.NotNull;


public interface BankService {
    void deposit(@NotNull DepositRequest depositRequest);

    void withdraw(@NotNull WithdrawRequest withdrawRequest);

    void transfer(@NotNull TransferRequest transferRequest);

}
