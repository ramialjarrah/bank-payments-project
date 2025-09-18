package io.progressoft.mainproject.model.repository.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Entity
@Table(name = "ACCOUNT")
public class AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "Id")
    String id;

    @ManyToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "USER_ID")
    UserEntity user;

    @Column(name = "ACCOUNT_NUMBER", unique = true)
    String accountNumber;

    @Column(name = "BALANCE")
    BigDecimal balance;

}
