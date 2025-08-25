package io.progressoft.mainproject.model.service.domain;

import io.progressoft.mainproject.model.repository.entities.UserEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
public class AccountDomain {
    BigDecimal balance;
    String accountNumber;
    UserEntity user;
}
