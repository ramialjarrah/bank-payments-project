package io.progressoft.mainproject.controller;

import io.progressoft.mainproject.dto.request.DepositRequest;
import io.progressoft.mainproject.dto.request.TransferRequest;
import io.progressoft.mainproject.dto.request.WithdrawRequest;
import io.progressoft.mainproject.model.service.BankService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/banks")
public class BankController {
    private final BankService bankService;

    public BankController(BankService bankService){
        this.bankService = bankService;
    }


    @PostMapping("/deposit")
    public void deposit(@RequestBody @Valid DepositRequest depositRequest){
        bankService.deposit(depositRequest);
    }

    @PostMapping("/withdraw")
    public void withdraw(@RequestBody @Valid WithdrawRequest withdrawRequest){
        bankService.withdraw(withdrawRequest);
    }

    @PostMapping("/transfer")
    public void transfer(@RequestBody @Valid TransferRequest transferRequest){
        bankService.transfer(transferRequest);
    }
}
