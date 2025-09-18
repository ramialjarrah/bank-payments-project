package io.progressoft.mainproject.model.service.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
public class AccountDomain {
    String id;
    UserDomain user;
    String accountNumber;
    BigDecimal balance;
}
