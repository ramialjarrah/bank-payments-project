package io.progressoft.mainproject.model.repository.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "USER")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "USER_ID")
    private String id;
    @Column(name = "USER_NAME")
    private String userName;
    @Column(name = "AGE")
    private Integer age;
    @Column(name = "ADDRESS")
    private String Address;
    @Column(name = "MOBILE_NUMBER")
    private String mobileNumber;
}
