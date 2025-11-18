package br.com.itau.creditlimit.application.service;

import br.com.itau.creditlimit.application.dto.CreditAnalysisResponseDTO;
import br.com.itau.creditlimit.domain.entity.Customer;
import br.com.itau.creditlimit.domain.policy.CreditPolicy;
import br.com.itau.creditlimit.domain.repository.CustomerRepository;
import br.com.itau.creditlimit.domain.service.PolicySelector;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CreditAnalysisService {

    private final CustomerRepository customerRepository;
    private final PolicySelector policySelector;

    @Transactional
    public CreditAnalysisResponseDTO analyzeCredit(UUID customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        CreditPolicy policy = policySelector.selectPolicy(customer.getCreditScore());

        BigDecimal calculatedLimit = policy.calculateLimit(customer.getMonthlyIncome());

        customer.setApprovedLimit(calculatedLimit);
        customerRepository.save(customer);

        return new CreditAnalysisResponseDTO(
                customer.getId(),
                customer.getCreditScore(),
                customer.getApprovedLimit()
        );
    }

    public Customer createCustomer(String name, String cpf, Integer score, BigDecimal income) {
        return customerRepository.save(new Customer(null, name, cpf, score, income, BigDecimal.ZERO));
    }
}