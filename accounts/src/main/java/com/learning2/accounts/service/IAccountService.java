package com.learning2.accounts.service;

import com.learning2.accounts.dtos.*;

public interface IAccountService {

    /**
     *
     * @param customersDTORequest
     * @return
     */
    ResponseDTO<CustomerResponseDTO> createAccount(CustomersDTORequest customersDTORequest);

    /**
     *
     * @param phoneNumber
     * @return
     */
    ResponseDTO<CombinedDTO> getAccount(String phoneNumber);


    /**
     *
     * @param accountNumber
     * @return
     */
    boolean isUpdatingAccount(Long accountNumber, UpdateCustomerDataDTO updateCustomerDataDTO);

    boolean deleteAccount(Long accountNumber);
    boolean getCustomer(String phoneNumber);
}
