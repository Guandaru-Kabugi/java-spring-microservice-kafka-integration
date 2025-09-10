package com.learning2.accounts.service;

import com.learning2.accounts.dtos.*;

import com.learning2.accounts.errors.CustomerAlreadyExistsException;
import com.learning2.accounts.errors.ResourceNotFoundException;
import com.learning2.accounts.mappers.AccountsMapper;
import com.learning2.accounts.mappers.CustomerMapper;
import com.learning2.accounts.models.Accounts;
import com.learning2.accounts.models.Customer;
import com.learning2.accounts.repository.AccountsRepository;
import com.learning2.accounts.repository.CustomerRepository;
import com.learning2.accounts.utils.AccountTypes;
import com.learning2.accounts.utils.Constants;
import com.learning2.accounts.utils.ResponseType;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.Collections;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
@Slf4j
public class AccountServiceImpl implements IAccountService{
    private final CustomerRepository customerRepository;
    private final AccountsRepository accountsRepository;
    private final StreamBridge streamBridge;


    @Override
    public ResponseDTO<CustomerResponseDTO> createAccount(CustomersDTORequest customersDTORequest) {
        Customer customer = new Customer();
        CustomerMapper.mapToCustomer(customersDTORequest, customer);
        Optional<Customer> existingCustomer = customerRepository.findByPhoneNumber(customersDTORequest.getPhoneNumber());
        if(existingCustomer.isPresent()){
            throw new CustomerAlreadyExistsException("Customer Already Exists with this number" + customersDTORequest.getPhoneNumber());
        }
        Customer newCustomer = customerRepository.save(customer);
        Accounts account = accountsRepository.save(newAccount(newCustomer));
        CustomerResponseDTO customerResponseDTO = CustomerMapper.mapToCustomerResponseDTO(newCustomer, new CustomerResponseDTO());
        ApiBody<CustomerResponseDTO> dtoApiBody = new ApiBody<>();
        dtoApiBody.setPayload(customerResponseDTO);
        sendCommunication(account, newCustomer);
        return new ResponseDTO<>(
                Collections.emptyMap(),
                dtoApiBody,
                "201 Success",
                "Customer created Successfully",
                ResponseType.SUCCESS
        );


    }

    //send rabbit mq messages
    private void sendCommunication(Accounts accounts, Customer customer){
        Message messageDTO = new Message(
                accounts.getAccountNumber(), customer.getName(), customer.getEmail(), customer.getPhoneNumber()
        );
        log.info("Sending message to rabbitmq for details: {}", messageDTO);
        var result = streamBridge.send("sendCommunication-out-0", messageDTO);
        log.info("Message sent to rabbitmq with result: {}", result);
    }


    private Accounts newAccount(Customer customer){
        Accounts account = new Accounts();
        account.setCustomerId(customer.getCustomerId());
        long randomAccNumber = 10000000000L + new Random().nextInt(900000000);
        account.setAccountNumber(randomAccNumber);
        account.setBranchAddress(Constants.ADDRESS);
        account.setAccountType(AccountTypes.SAVING);
        return account;

    }
    @Override
    public ResponseDTO<CombinedDTO> getAccount(String phoneNumber) {
        Customer customer = customerRepository.findByPhoneNumber(phoneNumber).orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", phoneNumber));
        Accounts accounts = accountsRepository.findByCustomerId(customer.getCustomerId()).orElseThrow(() -> new ResourceNotFoundException("Accounts", "CustomerId", customer.getCustomerId().toString()));
        CustomerResponseDTO customerResponseDTO = CustomerMapper.mapToCustomerResponseDTO(customer, new CustomerResponseDTO());
        AccountsResponseDTO accountsResponseDTO = AccountsMapper.mapToAccountsResponseDTO(new AccountsResponseDTO(), accounts);
        CombinedDTO combinedDTO = new CombinedDTO();
        combinedDTO.setAccountDetails(accountsResponseDTO);
        combinedDTO.setCustomerDetails(customerResponseDTO);

        ApiBody<CombinedDTO> dtoApiBody = new ApiBody<>();
        dtoApiBody.setPayload(combinedDTO);
        return new ResponseDTO<>(
                Collections.emptyMap(),
                dtoApiBody,
                "200 Success",
                "Customer fetched Successfully",
                ResponseType.SUCCESS
        );

    }

    @Override
    public boolean isUpdatingAccount(Long accountNumber, UpdateCustomerDataDTO updateCustomerDataDTO) {
        boolean isUpdating = false;
        Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(() -> new ResourceNotFoundException("Accounts", "AccountNumber", accountNumber.toString()));
        Customer customer = customerRepository.findById(accounts.getCustomerId()).orElseThrow(() -> new ResourceNotFoundException("Customer", "CustomerId", accounts.getCustomerId().toString()));
//        if(customer.getName().equals(updateCustomerDataDTO.getName()) && customer.getEmail().equals(updateCustomerDataDTO.getEmail()) && customer.getPhoneNumber().equals(updateCustomerDataDTO.getPhoneNumber())){
//            isUpdating = true;
//        }
        CustomerMapper.mapUpdatedCustomer(updateCustomerDataDTO, customer);
        customerRepository.save(customer);
        return true;
    }

    @Override
    public boolean deleteAccount(Long accountNumber) {
        Accounts accounts = accountsRepository.findById(accountNumber).orElseThrow(() -> new ResourceNotFoundException("Accounts", "AccountNumber", accountNumber.toString()));
        long customerId = accounts.getCustomerId();
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new ResourceNotFoundException("Customer", "customerId", String.valueOf(customerId)));
        customerRepository.delete(customer);
        accountsRepository.delete(accounts);
        return true;

    }

    @Override
    public boolean getCustomer(String phoneNumber) {
        boolean customerExists = customerRepository.findByPhoneNumber(phoneNumber).isPresent();
        if(customerExists){
            return true;
        }else{
            throw new ResourceNotFoundException("Customer", "mobileNumber", phoneNumber);
        }
    }




}
