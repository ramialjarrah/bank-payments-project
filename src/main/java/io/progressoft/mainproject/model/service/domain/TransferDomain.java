package io.progressoft.mainproject.model.service.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;


@Getter
@Setter
@AllArgsConstructor
public class TransferDomain {
    String timeStamp;
    String operationType;
    BigDecimal amount;
    String fromAccount;
    String toAccount;
}
