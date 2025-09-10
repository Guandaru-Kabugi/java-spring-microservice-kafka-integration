package com.learning2.message.functions;

import com.learning2.message.dto.Message;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.logging.Logger;

@Configuration
public class MessageFunctions {
    private static final Logger logger = Logger.getLogger(MessageFunctions.class.getName());
    @Bean
    public Function<Message, Message> email() {
        return message -> {
            logger.info("Sending message to user email: " + message.toString());
            return message;
        };
    }

    @Bean
    public Function<Message, Long> sms() {
        return message -> {
            logger.info("sending message to SMS: " + message.toString());
            return message.accountNumber();
        };
    }
}
