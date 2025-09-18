package io.progressoft.mainproject.controller;

import io.progressoft.mainproject.controller.dto.AccountResource;
import io.progressoft.mainproject.mapper.DomainResourceMapper;
import io.progressoft.mainproject.model.service.AccountService;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;
    private final DomainResourceMapper domainResourceMapper;
    public AccountController(AccountService accountService, DomainResourceMapper domainResourceMapper){
        this.accountService = accountService;
        this.domainResourceMapper = domainResourceMapper;
    }

    @PostMapping("/add")
    public void addAccount(@RequestBody AccountDomain accountDomain){
        accountService.addAccount(accountDomain);
    }

    @DeleteMapping("/{accountNumber}")
    public void deleteAccount(@PathVariable String accountNumber){
        accountService.deleteAccount(accountNumber);
    }

    @GetMapping("/{accountNumber}")
    public AccountResource getAccount(@PathVariable String accountNumber){
        return domainResourceMapper.DomainToResource(accountService.findByAccountNumber(accountNumber));
    }

    @PostMapping("/update")
    public AccountResource updateAccount(@RequestBody AccountResource accountResource){
        accountService.updateAccount(domainResourceMapper.ResourceToDomain(accountResource));
        return accountResource;
    }
}


