package io.progressoft.mainproject.model.repository;

import io.progressoft.mainproject.model.repository.entities.TransferEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransferRepository extends JpaRepository<TransferEntity,String> {

}
