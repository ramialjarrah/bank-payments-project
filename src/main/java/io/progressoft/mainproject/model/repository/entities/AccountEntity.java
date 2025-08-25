package io.progressoft.mainproject.model.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@ToString
public class AccountEntity {
    UserEntity user;
    String accountNumber;
    BigDecimal balance;


}
