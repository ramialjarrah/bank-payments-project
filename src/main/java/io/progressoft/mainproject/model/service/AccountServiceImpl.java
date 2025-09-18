package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.mapper.DomainEntityMapper;
import io.progressoft.mainproject.model.repository.AccountRepository;
import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.utility.validator.BeanValidator;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final DomainEntityMapper domainEntityMapper;


    public AccountServiceImpl(AccountRepository accountRepository, DomainEntityMapper domainEntityMapper) {
        this.accountRepository = accountRepository;
        this.domainEntityMapper = domainEntityMapper;
    }

    @Override
    public void addAccount(AccountDomain accountDomain) {

        BeanValidator.validate(accountDomain);
        if(accountDomain.getUser() == null){
            throw new RuntimeException("User cannot be null!");
        }
        if (accountRepository.findById(accountDomain.getAccountNumber()).isPresent()) {
            throw new RuntimeException("Account with this number already exists!");
        }
        accountRepository.save(domainEntityMapper.accountDomainToEntity(accountDomain));
    }

    @Override
    public AccountDomain findByAccountNumber(String accountNumber) {
        return domainEntityMapper.accountEntityToDomain(
                accountRepository.findByAccountNumber(accountNumber)
                        .orElseThrow(() -> new RuntimeException("account not found!"))
        );
    }

    @Override
    public void deleteAccount(String accountNumber) {
        BeanValidator.validate(accountNumber);
        AccountEntity accountEntity = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found!"));
        AccountDomain accountDomain = domainEntityMapper.accountEntityToDomain(accountEntity);
        accountRepository.delete(domainEntityMapper.accountDomainToEntity(accountDomain));
    }

    @Override
    public void updateAccount(AccountDomain accountDomain) {
        accountRepository.save(domainEntityMapper.accountDomainToEntity(accountDomain));
    }

}
