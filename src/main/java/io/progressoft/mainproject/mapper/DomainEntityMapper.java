package io.progressoft.mainproject.mapper;

import io.progressoft.mainproject.model.repository.entities.AccountEntity;
import io.progressoft.mainproject.model.repository.entities.TransferEntity;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.model.service.domain.TransferDomain;
import org.mapstruct.Mapper;

import java.util.List;


@Mapper(componentModel = "spring")
public interface DomainEntityMapper {
    AccountDomain accountEntityToDomain(AccountEntity accountEntity);
    AccountEntity accountDomainToEntity(AccountDomain accountDomain);
    TransferDomain transferEntityToDomain(TransferEntity transferEntity);
    TransferEntity transferDomainToEntity(TransferDomain transferDomain);
    List<TransferDomain> transferEntitiesToDomain(List<TransferEntity> transferEntities);
}
