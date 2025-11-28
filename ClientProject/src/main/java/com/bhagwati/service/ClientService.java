package com.bhagwati.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ClientService {

    private final WebClient webClient;

    @Value("${bank.api.username}")
    private String username;

    @Value("${bank.api.password}")
    private String password;

    @Value("${bank.api.url}")
    private String bankUrl;

    public ClientService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String callBankApi() {
        return webClient.post()
                .uri(bankUrl)
                .headers(headers -> headers.setBasicAuth(username, password))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
