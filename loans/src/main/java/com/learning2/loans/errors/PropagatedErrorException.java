package com.learning2.loans.errors;

import com.learning2.loans.dto.ErrorDTO;
import lombok.Getter;

@Getter
public class PropagatedErrorException extends RuntimeException {
    private final ErrorDTO errorDTO;

    public PropagatedErrorException(ErrorDTO errorDTO) {
        super(errorDTO.getStatusMessage());
        this.errorDTO = errorDTO;
    }



}
