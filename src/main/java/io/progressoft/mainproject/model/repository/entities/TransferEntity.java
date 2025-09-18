package io.progressoft.mainproject.model.repository.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "TRANSACTIONS")
public class TransferEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ID")
    String id;
    @Column(name = "TIME_STAMP")
    String timeStamp;
    @Column(name = "OPERATION_TYPE")
    String operationType;
    @Column(name = "AMOUNT")
    BigDecimal amount;
    @Column(name = "FROM_ACCOUNT_NUM")
    String fromAccount;
    @Column(name = "TO_ACCOUNT_NUM")
    String toAccount;
}
