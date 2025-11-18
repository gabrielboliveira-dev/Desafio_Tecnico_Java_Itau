package br.com.itau.creditlimit.domain.policy.impl;

import br.com.itau.creditlimit.domain.policy.CreditPolicy;
import java.math.BigDecimal;

public class LowScorePolicy implements CreditPolicy {
    @Override
    public BigDecimal calculateLimit(BigDecimal monthlyIncome) {
        return BigDecimal.ZERO;
    }
}