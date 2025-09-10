package com.learning2.loans.httpinterface;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning2.loans.dto.ErrorDTO;
import com.learning2.loans.errors.PropagatedErrorException;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

@Configuration
public class HttpConfig {
    private final ObjectMapper objectMapper;


    public HttpConfig(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Bean
    @LoadBalanced
    public RestClient.Builder getRestClientBuilder(){
        return (RestClient.Builder) RestClient.builder()
                .defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
                    String body;
                    try{
                        body = new String(response.getBody().readAllBytes(), StandardCharsets.UTF_8);
                    } catch (IOException e) {
                        body = "Unable to read response body";
                    }
                    ErrorDTO errorDTO;
                    try{
                        errorDTO = objectMapper.readValue(body, ErrorDTO.class);
                    }catch (Exception e){
                        errorDTO = new ErrorDTO(
                                request.getURI().getPath(),
                                (HttpStatus) response.getStatusCode(),
                                body,
                                LocalDateTime.now()
                        );
                    }
                    throw new PropagatedErrorException(errorDTO);
                });
    }

    @Bean
    public HttpInterfaceProvider httpInterfaceProvider(RestClient.Builder builder) {
        RestClient restClient = builder.baseUrl("lb://accounts").build();
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();

        return factory.createClient(HttpInterfaceProvider.class);
    }



}
