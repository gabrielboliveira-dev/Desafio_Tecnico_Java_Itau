package br.com.itau.creditlimit.domain.service;

import br.com.itau.creditlimit.domain.policy.CreditPolicy;
import br.com.itau.creditlimit.domain.policy.impl.HighScorePolicy;
import br.com.itau.creditlimit.domain.policy.impl.LowScorePolicy;
import br.com.itau.creditlimit.domain.policy.impl.MidScorePolicy;
import org.springframework.stereotype.Component;

@Component
public class PolicySelector {

    private final CreditPolicy lowScore = new LowScorePolicy();
    private final CreditPolicy midScore = new MidScorePolicy();
    private final CreditPolicy highScore = new HighScorePolicy();

    public CreditPolicy selectPolicy(Integer score) {
        if (score > 800) {
            return highScore;
        } else if (score >= 500) {
            return midScore;
        } else {
            return lowScore;
        }
    }
}