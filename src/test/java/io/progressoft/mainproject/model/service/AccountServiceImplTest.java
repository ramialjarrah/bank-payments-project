package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.mapper.DomainEntityMapper;
import io.progressoft.mainproject.model.repository.AccountRepository;
import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.repository.entities.UserEntity;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.model.service.domain.UserDomain;
import jakarta.validation.Validation;
import jakarta.validation.ValidationException;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AccountServiceImplTest {

    @Mock
    private AccountRepository accountRepository;
    @Mock
    private DomainEntityMapper domainEntityMapper;
    @InjectMocks
    private AccountService accountService;

    private static Validator VALIDATOR;

    @BeforeEach
    void setUp() {
        accountRepository = mock(AccountRepository.class);
        domainEntityMapper = mock(DomainEntityMapper.class);
        accountService = new AccountServiceImpl(accountRepository, domainEntityMapper);
        VALIDATOR = Validation.buildDefaultValidatorFactory().getValidator();
    }

    @Test
    public void GivenNullAccountDomain_whenCallingAddAccount_thenGiveException() {
        assertThrows(ValidationException.class,
                () -> accountService.addAccount(null));
    }

    @Test
    public void GivenNullUserDomain_whenCallingAddAccount_thenGiveException() {
        AccountDomain accountDomain = new AccountDomain("ksldkd", null, "1234", BigDecimal.valueOf(500));
        Exception ex = assertThrows(RuntimeException.class, () -> accountService.addAccount(accountDomain));
        assertEquals("User cannot be null!", ex.getMessage());
    }

    @Test
    public void GivenCorrectAccountDomain_whenCallingAddAccount_thenSaveIsCalled() {
        UserDomain userDomain = mock(UserDomain.class);
        AccountDomain accountDomain = new AccountDomain("ksldkd", userDomain, "1234", BigDecimal.valueOf(500));
        AccountEntity accountEntity = mock(AccountEntity.class);
        when(domainEntityMapper.accountDomainToEntity(accountDomain)).thenReturn(accountEntity);
        accountService.addAccount(accountDomain);
        Mockito.verify(accountRepository).save(accountEntity);
    }

    @Test
    void GivenNullAccountNumber_whenDeleteAccount_thenValidationException() {
        assertThrows(ValidationException.class,
                () -> accountService.deleteAccount(null));
    }

    @Test
    void GivenNotFoundAccountNumber_whenDeleteAccount_thenThrowException() {
        String accountNumber = "9999";
        when(accountRepository.findByAccountNumber(accountNumber)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> accountService.deleteAccount(accountNumber));

        assertEquals("Account not found!", ex.getMessage());
    }

    @Test
    void GivenExistingAccountNumber_whenDeleteAccount_thenDeleteEntity() {
        String accountNumber = "1234";

        AccountEntity entity = new AccountEntity("id1", mock(UserEntity.class), accountNumber, BigDecimal.valueOf(500));
        AccountDomain domain = new AccountDomain("id1", mock(UserDomain.class), accountNumber, BigDecimal.valueOf(500));

        when(accountRepository.findByAccountNumber(accountNumber)).thenReturn(Optional.of(entity));
        when(domainEntityMapper.accountEntityToDomain(entity)).thenReturn(domain);

        when(domainEntityMapper.accountDomainToEntity(domain)).thenReturn(entity);

        accountService.deleteAccount(accountNumber);

        Mockito.verify(accountRepository).delete(entity);
    }



}