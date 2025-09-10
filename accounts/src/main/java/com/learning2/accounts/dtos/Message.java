package com.learning2.accounts.dtos;

public record Message(
        Long accountNumber, String name, String email, String mobileNumber) {

}

