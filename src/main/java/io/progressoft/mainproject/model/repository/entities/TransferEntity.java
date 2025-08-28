package io.progressoft.mainproject.model.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class TransferEntity {
    String timeStamp;
    String operationType;
    BigDecimal amount;
    String debited;
    String credited;
}
