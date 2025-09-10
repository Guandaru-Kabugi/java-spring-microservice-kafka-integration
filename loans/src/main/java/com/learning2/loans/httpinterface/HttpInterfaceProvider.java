package com.learning2.loans.httpinterface;

import com.learning2.loans.dto.CombinedDTO;
import com.learning2.loans.dto.ResponseDTO;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange
public interface HttpInterfaceProvider {

    @GetExchange("/api/v1/customers/fetch")
    ResponseDTO<CombinedDTO> getCustomer(@RequestParam("phoneNumber") String phoneNumber);
}
