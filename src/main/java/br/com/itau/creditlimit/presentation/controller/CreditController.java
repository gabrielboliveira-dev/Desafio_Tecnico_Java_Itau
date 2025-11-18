package br.com.itau.creditlimit.presentation.controller;

import br.com.itau.creditlimit.application.dto.CreditAnalysisResponseDTO;
import br.com.itau.creditlimit.application.service.CreditAnalysisService;
import br.com.itau.creditlimit.domain.entity.Customer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/credit")
@RequiredArgsConstructor
public class CreditController {

    private final CreditAnalysisService service;

    @PostMapping("/analysis/{customerId}")
    public ResponseEntity<CreditAnalysisResponseDTO> analyze(@PathVariable UUID customerId) {
        return ResponseEntity.ok(service.analyzeCredit(customerId));
    }

    @PostMapping("/setup")
    public ResponseEntity<Customer> create(@RequestParam String name, @RequestParam Integer score, @RequestParam BigDecimal income) {
        String fakeCpf = UUID.randomUUID().toString().substring(0, 11);
        return ResponseEntity.ok(service.createCustomer(name, fakeCpf, score, income));
    }
}