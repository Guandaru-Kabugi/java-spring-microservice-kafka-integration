package com.learning2.loans.service;

import com.learning2.loans.dto.LoansRequestDTO;
import com.learning2.loans.dto.LoansResponseDTO;
import com.learning2.loans.dto.ResponseDTO;

import java.util.List;

public interface ILoanService {
    /**
     *
     * @param loansRequestDTO
     * @return LoansResponseDTO
     */
    ResponseDTO<LoansResponseDTO> createLoan(LoansRequestDTO loansRequestDTO);
    ResponseDTO<List<LoansResponseDTO>> getLoans();
    ResponseDTO<LoansResponseDTO> getLoanById(String phoneNumber);
}
