package io.progressoft.mainproject.model.service.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;

@NotNull(message = "TransferRequest cannot be null!")
public record TransferRequest(

        @NotNull(message = "your account number cannot be null!")
        @Size(min = 4, max = 4, message = "Account Number size must be 4!")
        @NumberFormat
        String fromAccountNum,

        @NotNull(message = "credited account cannot be null!")
        @Size(min = 4, max = 4, message = "Account Number size must be 4 numbers!")
        @NumberFormat
        String toAccountNum,

        @NotNull(message = "amount to transfer cannot be null!")
        @Positive(message = "Amount must be positive!")
        BigDecimal amount
) {
}
