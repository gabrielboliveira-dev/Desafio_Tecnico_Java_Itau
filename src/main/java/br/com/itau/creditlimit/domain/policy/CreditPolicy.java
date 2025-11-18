package br.com.itau.creditlimit.domain.policy;

import java.math.BigDecimal;

public interface CreditPolicy {

    BigDecimal calculateLimit(BigDecimal monthlyIncome);
}