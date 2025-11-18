package br.com.itau.creditlimit.application.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;
import java.util.UUID;

@Data @AllArgsConstructor
public class CreditAnalysisResponseDTO {
    private UUID customerId;
    private Integer score;
    private BigDecimal approvedLimit;
}