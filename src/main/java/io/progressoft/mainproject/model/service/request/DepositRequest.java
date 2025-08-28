package io.progressoft.mainproject.model.service.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;

@NotNull(message = "DepositRequest cannot be null!")
public record DepositRequest(

        @NotNull(message = "Account number cannot be null!")
        @Size(min = 4, max = 4, message = "Account number size must be 4 numbers!")
        @NumberFormat
        String accountNumber,

        @NotNull(message = "Amount to deposit cannot be null!")
        @Positive(message = "Amount must be positive!")
        BigDecimal amount
) {
}
