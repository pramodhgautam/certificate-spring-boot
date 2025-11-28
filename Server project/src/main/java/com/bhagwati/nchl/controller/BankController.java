package com.bhagwati.nchl.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class BankController {

    @PostMapping("/connect")
    public ResponseEntity<String> connect() {
        return ResponseEntity.ok("Authenticated with mTLS + Basic Auth!");
    }
}
