package io.progressoft.mainproject.model.repository;

import io.progressoft.mainproject.model.repository.entities.TransferEntity;

import java.util.List;

public interface TransferRepository {
    void record(TransferEntity transferEntity);

    List<String[]> getAllTransfers();
}
