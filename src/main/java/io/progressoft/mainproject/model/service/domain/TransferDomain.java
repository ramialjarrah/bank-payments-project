package io.progressoft.mainproject.model.service.domain;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@Getter
@Setter
public class TransferDomain {
    String timeStamp;
    String operationType;
    BigDecimal amount;
    String debited;
    String credited;
}
