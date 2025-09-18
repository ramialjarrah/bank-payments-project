package io.progressoft.mainproject.model.service.domain;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class UserDomain {
    String id;
    String userName;
    Integer age;
    String Address;
    String mobileNumber;
}
