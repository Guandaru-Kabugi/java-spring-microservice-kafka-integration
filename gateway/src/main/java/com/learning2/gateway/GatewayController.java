package com.learning2.gateway;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
public class GatewayController {

    // ✅ Add these to handle POST requests as fallbacks
    @PostMapping("/fallback/customer")
    public ResponseEntity<List<String>> fallBackCustomerPost() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Collections.singletonList("Accounts Service Unavailable"));
    }
    // ✅ Add these to handle POST requests as fallbacks
    @PostMapping("/fallback/loan")
    public ResponseEntity<List<String>> fallBackLoanPost() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Collections.singletonList("Loans Service Unavailable"));
    }
    @GetMapping("/fallback/loan")
    public ResponseEntity<List<String>> fallBackLoanGet() {
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Collections.singletonList("Loans Service Unavailable"));
    }
}
