package com.learning2.accounts.mappers;

import com.learning2.accounts.dtos.CustomerResponseDTO;
import com.learning2.accounts.dtos.CustomersDTORequest;
import com.learning2.accounts.dtos.UpdateCustomerDataDTO;
import com.learning2.accounts.models.Customer;

public class CustomerMapper {

    public static CustomerResponseDTO mapToCustomerResponseDTO(Customer customer, CustomerResponseDTO customerResponseDTO) {
        customerResponseDTO.setCustomerId(customer.getCustomerId());
        customerResponseDTO.setName(customer.getName());
        customerResponseDTO.setPhoneNumber(customer.getPhoneNumber());
        customerResponseDTO.setEmail(customer.getEmail());
        return customerResponseDTO;
    }
    public static void mapToCustomer(CustomersDTORequest customersDTORequest, Customer customer) {
        customer.setName(customersDTORequest.getName());
        customer.setPhoneNumber(customersDTORequest.getPhoneNumber());
        customer.setEmail(customersDTORequest.getEmail());
    }
    public static void mapUpdatedCustomer(UpdateCustomerDataDTO updateCustomerDataDTO, Customer customer){
        customer.setName(updateCustomerDataDTO.getName());
        customer.setPhoneNumber(updateCustomerDataDTO.getPhoneNumber());
        customer.setEmail(updateCustomerDataDTO.getEmail());
    }

}
