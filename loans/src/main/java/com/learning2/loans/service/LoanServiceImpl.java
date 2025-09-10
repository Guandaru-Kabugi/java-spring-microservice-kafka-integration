package com.learning2.loans.service;

import com.learning2.loans.dto.*;
import com.learning2.loans.entity.Loan;
import com.learning2.loans.errors.LoanAlreadyExistsException;
import com.learning2.loans.errors.LoanResourceNotFoundException;
import com.learning2.loans.errors.PropagatedErrorException;
import com.learning2.loans.httpinterface.CustomerClientService;
import com.learning2.loans.httpinterface.HttpInterfaceProvider;
import com.learning2.loans.mapper.LoansMapper;
import com.learning2.loans.repository.LoanRepository;
import com.learning2.loans.util.ResponseType;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class LoanServiceImpl implements ILoanService{

    private final LoanRepository loanRepository;
    private final CustomerClientService customerClientService;
    private final HttpInterfaceProvider httpInterfaceProvider;
    @Override
        public ResponseDTO<LoansResponseDTO> createLoan(LoansRequestDTO loansRequestDTO) {
            //validate that no existing loan is present.
            Optional<Loan> loan = loanRepository.findByMobileNumber(loansRequestDTO.getMobileNumber());
            if (loan.isPresent()){
                throw new LoanAlreadyExistsException("Loan already exists for the mobile number");
            }
            ResponseDTO<CombinedDTO> customer = httpInterfaceProvider.getCustomer(loansRequestDTO.getMobileNumber());
            Loan loan1 = new Loan();
            Loan mappedLoan = LoansMapper.mapToLoan(loansRequestDTO, loan1);
            loanRepository.save(mappedLoan);
            LoansResponseDTO mappedResponse = LoansMapper.mapToLoansDTO(loan1, new LoansResponseDTO());
            ApiBody<LoansResponseDTO> apiBody = new ApiBody<>(mappedResponse, null);
            return new ResponseDTO<>(
                    Collections.emptyMap(),
                    apiBody,
                    "201",
                    "Loan Created Successfully",
                    ResponseType.SUCCESS
            );

        }
//    @Override
//    public ResponseDTO<LoansResponseDTO> createLoan(LoansRequestDTO loansRequestDTO) {
//        //validate that no existing loan is present.
//        Optional<Loan> loan = loanRepository.findByMobileNumber(loansRequestDTO.getMobileNumber());
//        if (loan.isPresent()){
//            throw new LoanAlreadyExistsException("Loan already exists for the mobile number");
//        }
//        ResponseDTO<CombinedDTO> customerResponse = customerClientService.getCustomerByPhone(loansRequestDTO.getMobileNumber());
//        if (customerResponse.getStatusCode().equals("503")){
//            throw new RuntimeException("Customer service unavailable");
//        }
//        Loan loan1 = new Loan();
//        Loan mappedLoan = LoansMapper.mapToLoan(loansRequestDTO, loan1);
//        loanRepository.save(mappedLoan);
//        LoansResponseDTO mappedResponse = LoansMapper.mapToLoansDTO(loan1, new LoansResponseDTO());
//        ApiBody<LoansResponseDTO> apiBody = new ApiBody<>(mappedResponse, null);
//        return new ResponseDTO<>(
//                Collections.emptyMap(),
//                apiBody,
//                "201",
//                "Loan Created Successfully",
//                ResponseType.SUCCESS
//        );
//
//    }

    @Override
    public ResponseDTO<List<LoansResponseDTO>> getLoans() {
        List<LoansResponseDTO> loans = loanRepository.findAll().stream().map((loan) -> LoansMapper.mapToLoansDTO(loan, new LoansResponseDTO())).toList();
        ApiBody<List<LoansResponseDTO>> apiBody = new ApiBody<>(loans, null);
        return new ResponseDTO<>(
                Collections.emptyMap(),
                apiBody,
                "200 Success",
                "List of Loans",
                ResponseType.SUCCESS
        );
    }

    @Override
    public ResponseDTO<LoansResponseDTO> getLoanById(String phoneNumber) {
        Loan loan = loanRepository.findByMobileNumber(phoneNumber).orElseThrow(() -> new LoanResourceNotFoundException("Loan", "Mobile Number", phoneNumber));
        LoansResponseDTO mappedResponse = LoansMapper.mapToLoansDTO(loan, new LoansResponseDTO());
        ApiBody<LoansResponseDTO> apiBody = new ApiBody<>(mappedResponse, null);
        return new ResponseDTO<>(
                Collections.emptyMap(),
                apiBody,
                "200 Success",
                "Loan Details",
                ResponseType.SUCCESS
        );
    }

}
