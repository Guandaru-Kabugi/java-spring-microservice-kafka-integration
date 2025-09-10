package com.learning2.loans.httpinterface;

import com.learning2.loans.dto.CombinedDTO;
import com.learning2.loans.dto.ResponseDTO;
import com.learning2.loans.util.ResponseType;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerClientService {

    private final HttpInterfaceProvider httpInterfaceProvider;

    @CircuitBreaker(name = "customerService", fallbackMethod = "getCustomerFallback")
    public ResponseDTO<CombinedDTO> getCustomerByPhone(String phoneNumber) {
        return httpInterfaceProvider.getCustomer(phoneNumber);
    }
}

