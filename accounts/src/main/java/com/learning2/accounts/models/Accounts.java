package com.learning2.accounts.models;

import com.learning2.accounts.utils.AccountTypes;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Accounts{

    @Enumerated(EnumType.STRING)
    private AccountTypes accountType;
    private Long customerId;

    @Id
    private Long accountNumber;
    private String branchAddress;
}
