package com.learning2.loans.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Schema(name = "LoansResponse", description = "Schema that holds Loans Details")
@Data
public class LoansResponseDTO {

    @Schema(description = "Loan Id", example = "1")
    private long loanId;

    @Schema(description = "Mobile Number of Customer", example = "1234567890")
    private String mobileNumber;

    @Schema(description = "Loan Number", example = "1234567890")
    private String loanNumber;

    @Schema(description = "Loan Type", example = "Home Loan")
    private String loanType;

    @Schema(description = "Total Loan Amount", example = "100000")
    private int totalLoan;

    @Schema(description = "Amount Paid", example = "10000")
    private int amountPaid;

    @Schema(description = "Outstanding Loan", example = "10000")
    private int outstandingLoan;
}
