package io.progressoft.mainproject.mapper;

import io.progressoft.mainproject.controller.dto.AccountResource;
import io.progressoft.mainproject.controller.dto.UserResource;
import io.progressoft.mainproject.model.service.domain.AccountDomain;
import io.progressoft.mainproject.model.service.domain.UserDomain;
import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;


@Mapper(componentModel = "spring")
public interface DomainResourceMapper {

    AccountDomain ResourceToDomain(AccountResource accountResource);
    AccountResource DomainToResource(AccountDomain accountDomain);
    UserDomain UserResourceToDomain(UserResource userResource);
    UserResource UserDomainToResource(UserDomain userDomain);
}
