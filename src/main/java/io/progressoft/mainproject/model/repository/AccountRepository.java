package io.progressoft.mainproject.model.repository;

import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<AccountEntity,String> {
Optional<AccountEntity> findByAccountNumber(@NotNull String accountNumber);
}
