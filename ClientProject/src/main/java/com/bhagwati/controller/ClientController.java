package com.bhagwati.controller;

import com.bhagwati.service.ClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/call-bank")
    public String callBank() {
        return clientService.callBankApi();
    }
}
