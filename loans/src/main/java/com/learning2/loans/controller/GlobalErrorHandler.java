package com.learning2.loans.controller;

import com.learning2.loans.dto.ErrorDTO;
import com.learning2.loans.errors.LoanAlreadyExistsException;
import com.learning2.loans.errors.LoanResourceNotFoundException;
import com.learning2.loans.errors.PropagatedErrorException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalErrorHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        List<ObjectError> validatErrorList = ex.getBindingResult().getAllErrors();
        validatErrorList.forEach(
                objectError -> {
                    String fieldName = ((org.springframework.validation.FieldError) objectError).getField();
                    String errorMessage = objectError.getDefaultMessage();
                    errors.put(fieldName, errorMessage);
                }
        );
        return new ResponseEntity<>(errors, headers, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(LoanAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleLoanAlreadyExistsException(LoanAlreadyExistsException ex, WebRequest request){
        ErrorDTO errorDTO = new ErrorDTO(
                request.getDescription(false),
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleExceptions(Exception ex, WebRequest request){
        ErrorDTO errorDTO = new ErrorDTO(
                request.getDescription(false),
                HttpStatus.INTERNAL_SERVER_ERROR,
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(PropagatedErrorException.class)
    public ResponseEntity<ErrorDTO> handlePropagatedErrorException(PropagatedErrorException ex, WebRequest request){
        ErrorDTO errorDTO = ex.getErrorDTO();
        return new ResponseEntity<>(errorDTO, errorDTO.getErrorCode());
    }

    @ExceptionHandler(LoanResourceNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleResourceNotFoundException(LoanResourceNotFoundException ex, WebRequest request){
        ErrorDTO errorDTO = new ErrorDTO(
                request.getDescription(false),
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                LocalDateTime.now()
        );
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);

    }
}
