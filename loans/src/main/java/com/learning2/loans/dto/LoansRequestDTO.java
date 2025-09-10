package com.learning2.loans.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Schema(name = "LoansRequest", description = "Schema that holds Loans Details")
@Data
public class LoansRequestDTO {

    @NotEmpty(message = "Mobile Number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number should be 10 digits")
    @Schema(description = "Mobile Number of Customer", example = "1234567890")
    private String mobileNumber;


    //@NotEmpty(message = "Loan Number is mandatory")
    @Pattern(regexp = "^[0-9]{10}$", message = "Loan number should be 10 digits")
    @Schema(description = "Loan Number", example = "1234567890")
    private String loanNumber;

    @NotEmpty(message = "Loan Type is mandatory")
    @Schema(description = "Loan Type", example = "Home Loan")
    private String loanType;

    @Positive(message = "Total Loan Amount should be greater than zero")
    @Schema(description = "Total Loan Amount", example = "100000")
    private int totalLoan;

    @PositiveOrZero(message = "Amount Paid should be greater than or equal to zero")
    @Schema(description = "Amount Paid", example = "10000")
    private int amountPaid;

    @PositiveOrZero(message = "Outstanding Loan should be greater than or equal to zero")
    @Schema(description = "Outstanding Loan", example = "10000")
    private int outstandingLoan;
}
