package io.progressoft.mainproject.model.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class UserEntity {

    String userName;
    Integer age;
    String Address;
    String mobileNumber;

}
