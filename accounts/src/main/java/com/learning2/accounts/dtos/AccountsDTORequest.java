package com.learning2.accounts.dtos;

import com.learning2.accounts.utils.AccountTypes;
import lombok.Data;

@Data
public class AccountsDTORequest {

    public AccountTypes accountType;
    public Long accountNumber;
    public String branchAddress;
}
