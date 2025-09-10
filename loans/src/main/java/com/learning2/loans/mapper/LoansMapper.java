package com.learning2.loans.mapper;

import com.learning2.loans.dto.LoansRequestDTO;
import com.learning2.loans.dto.LoansResponseDTO;
import com.learning2.loans.entity.Loan;

import java.util.Random;

public class LoansMapper {

    public static LoansResponseDTO mapToLoansDTO(Loan loan, LoansResponseDTO loansResponseDTO){
        loansResponseDTO.setLoanId(loan.getLoanId());
        loansResponseDTO.setLoanNumber(loan.getLoanNumber());
        loansResponseDTO.setLoanType(loan.getLoanType());
        loansResponseDTO.setMobileNumber(loan.getMobileNumber());
        loansResponseDTO.setTotalLoan(loan.getTotalLoan());
        loansResponseDTO.setAmountPaid(loan.getAmountPaid());
        loansResponseDTO.setOutstandingLoan(loan.getOutstandingLoan());
        return loansResponseDTO;
    }

    public static Loan mapToLoan(LoansRequestDTO loansRequestDTO, Loan loan){
        long randomLoanNumber = 10000000000L + new Random().nextInt(900000000);
        loan.setLoanNumber(String.valueOf(randomLoanNumber));
        loan.setLoanType(loansRequestDTO.getLoanType());
        loan.setMobileNumber(loansRequestDTO.getMobileNumber());
        loan.setTotalLoan(loansRequestDTO.getTotalLoan());
        loan.setAmountPaid(loansRequestDTO.getAmountPaid());
        loan.setOutstandingLoan(loansRequestDTO.getOutstandingLoan());
        return loan;
    }
}
