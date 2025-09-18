package io.progressoft.mainproject.model.service;

import io.progressoft.mainproject.mapper.DomainEntityMapper;
import io.progressoft.mainproject.model.repository.TransferRepository;
import io.progressoft.mainproject.model.service.domain.TransferDomain;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransferServiceImpl implements TransferService {
    private final TransferRepository transferRepository;
    private final DomainEntityMapper domainEntityMapper;

    public TransferServiceImpl(TransferRepository transferRepository,DomainEntityMapper domainEntityMapper){
        this.transferRepository = transferRepository;
        this.domainEntityMapper = domainEntityMapper;
    }
    @Override
    public void record(TransferDomain transferDomain) {
        transferRepository.save(domainEntityMapper.transferDomainToEntity(transferDomain));
    }

    @Override
    public List<TransferDomain> getAllTransfers() {
        return domainEntityMapper.transferEntitiesToDomain(transferRepository.findAll());
    }
}
