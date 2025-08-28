package io.progressoft.mainproject.model.service.domain;

import io.progressoft.mainproject.model.repository.entities.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
public class AccountDomain {
    UserEntity user;
    String accountNumber;
    BigDecimal balance;
}
