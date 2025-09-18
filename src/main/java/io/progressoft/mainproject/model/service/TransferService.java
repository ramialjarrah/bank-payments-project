package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.model.service.domain.TransferDomain;

import java.util.List;

public interface TransferService {
    void record(TransferDomain transferDomain);

    List<TransferDomain> getAllTransfers();

}
