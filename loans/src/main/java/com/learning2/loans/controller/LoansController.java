package com.learning2.loans.controller;

import com.learning2.loans.dto.LoansRequestDTO;
import com.learning2.loans.dto.LoansResponseDTO;
import com.learning2.loans.dto.ResponseDTO;
import com.learning2.loans.service.ILoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Loans", description = "Operations pertaining to loans")
@AllArgsConstructor
@RequestMapping("/api/v1/loans")
@Validated
public class LoansController {

    private ILoanService loanService;


    @PostMapping("/create")
    @Operation(summary = "Create a new loan", description = "Creates a new loan and returns the newly created loan details")
    @ApiResponse(responseCode = "201", description = "Created Loan Successfully",
            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = LoansResponseDTO.class)
            )

    )
    public ResponseEntity<ResponseDTO<LoansResponseDTO>> createLoan(@Valid @RequestBody LoansRequestDTO loansRequestDTO){
        return ResponseEntity.status(201).body(loanService.createLoan(loansRequestDTO));
    }

    @GetMapping("/fetch")
    @Operation(summary = "Fetch loan details", description = "Returns loan details for a given phone number")
    @ApiResponse(
            responseCode = "200",
            description = "Fetch loan by Mobile Number",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ResponseDTO.class)
            )
    )
    public ResponseEntity<ResponseDTO<LoansResponseDTO>> getLoanById(@RequestParam @Pattern(regexp = "^[0-9]{10}$", message = "phone number should be 10 digits") String phoneNumber){
        return ResponseEntity.ok(loanService.getLoanById(phoneNumber));
    }
    @GetMapping("/all")
    @Operation(summary = "Fetch all loan details", description = "Returns all loan details")
    @ApiResponse(
            responseCode = "200",
            description = "Fetch all loan details",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = ResponseDTO.class)
            )
    )
    public ResponseEntity<ResponseDTO<List<LoansResponseDTO>>> getAllLoans(){
        return ResponseEntity.ok().body(loanService.getLoans());
    }
}
